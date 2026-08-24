package sn.iage.isi.examenmicrofinance.controller;

import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.iage.isi.examenmicrofinance.dao.AccountDAO;
import sn.iage.isi.examenmicrofinance.model.Account;
import sn.iage.isi.examenmicrofinance.model.Operation;
import sn.iage.isi.examenmicrofinance.model.User;
import sn.iage.isi.examenmicrofinance.service.OperationService;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/operations/*")
public class OperationServlet extends HttpServlet {

    private final OperationService operationService = new OperationService();
    private final AccountDAO accountDAO = new AccountDAO();

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            listOperations(req, resp);
            return;
        }

        if (pathInfo.equals("/deposit")) {
            showDepositForm(req, resp);
            return;
        }

        if (pathInfo.equals("/withdraw")) {
            showWithdrawForm(req, resp);
            return;
        }

        if (pathInfo.equals("/transfer")) {
            showTransferForm(req, resp);
            return;
        }

        if (pathInfo.equals("/export-csv")) {
            exportCsv(req, resp);
            return;
        }

        if (pathInfo.equals("/pdf")) {
            generatePdf(req, resp);
            return;
        }

        String[] parts = pathInfo.split("/");

        if (parts.length == 2) {
            try {
                Long id = Long.parseLong(parts[1]);
                showDetails(req, resp, id);
            } catch (NumberFormatException e) {
                resp.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Identifiant invalide."
                );
            }
            return;
        }

        resp.sendError(HttpServletResponse.SC_NOT_FOUND);
    }

    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String pathInfo = req.getPathInfo();

        if (pathInfo == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        switch (pathInfo) {
            case "/deposit":
                deposit(req, resp);
                break;
            case "/withdraw":
                withdraw(req, resp);
                break;
            case "/transfer":
                transfer(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void listOperations(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String keyword = req.getParameter("keyword");

        String typeParam = req.getParameter("type");
        Operation.Type type = null;

        if (typeParam != null && !typeParam.isBlank()) {
            try {
                type = Operation.Type.valueOf(typeParam);
            } catch (IllegalArgumentException ignored) {
                type = null;
            }
        }

        String accountIdParam = req.getParameter("accountId");
        Long accountId = null;

        if (accountIdParam != null && !accountIdParam.isBlank()) {
            try {
                accountId = Long.parseLong(accountIdParam);
            } catch (NumberFormatException ignored) {
                accountId = null;
            }
        }

        int page = 1;
        String pageParam = req.getParameter("page");

        if (pageParam != null && !pageParam.isBlank()) {
            try {
                page = Math.max(1, Integer.parseInt(pageParam));
            } catch (NumberFormatException ignored) {
                page = 1;
            }
        }

        List<Operation> operations =
                operationService.search(
                        keyword,
                        type,
                        accountId,
                        page
                );

        long totalOperations =
                operationService.countSearch(
                        keyword,
                        type,
                        accountId
                );

        int totalPages =
                operationService.getTotalPages(
                        keyword,
                        type,
                        accountId
                );

        req.setAttribute("operations", operations);
        req.setAttribute("keyword", keyword);
        req.setAttribute("type", type);
        req.setAttribute("accountId", accountId);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages", Math.max(1, totalPages));
        req.setAttribute("totalOperations", totalOperations);

        if (accountId != null) {
            try {
                Account account =
                        accountDAO.findAccountById(accountId);
                req.setAttribute("account", account);
            } catch (EntityNotFoundException ignored) {
                req.setAttribute("account", null);
            }
        }

        req.getRequestDispatcher(
                "/WEB-INF/views/operations/list.jsp"
        ).forward(req, resp);
    }

    private void showDepositForm(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String accountIdParam =
                req.getParameter("accountId");

        if (accountIdParam == null ||
                accountIdParam.isBlank()) {
            resp.sendRedirect(
                    req.getContextPath() + "/accounts"
            );
            return;
        }

        try {
            Long accountId =
                    Long.parseLong(accountIdParam);

            Account account =
                    accountDAO.findAccountById(accountId);

            req.setAttribute("account", account);

            req.getRequestDispatcher(
                    "/WEB-INF/views/operations/deposit.jsp"
            ).forward(req, resp);

        } catch (NumberFormatException |
                 EntityNotFoundException e) {

            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Compte introuvable."
            );
        }
    }

    private void showWithdrawForm(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String accountIdParam =
                req.getParameter("accountId");

        if (accountIdParam == null ||
                accountIdParam.isBlank()) {
            resp.sendRedirect(
                    req.getContextPath() + "/accounts"
            );
            return;
        }

        try {
            Long accountId =
                    Long.parseLong(accountIdParam);

            Account account =
                    accountDAO.findAccountById(accountId);

            req.setAttribute("account", account);

            req.getRequestDispatcher(
                    "/WEB-INF/views/operations/withdraw.jsp"
            ).forward(req, resp);

        } catch (NumberFormatException |
                 EntityNotFoundException e) {

            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Compte introuvable."
            );
        }
    }

    private void showTransferForm(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        List<Account> accounts =
                accountDAO.listAllAccounts();

        req.setAttribute("accounts", accounts);

        req.getRequestDispatcher(
                "/WEB-INF/views/operations/transfer.jsp"
        ).forward(req, resp);
    }

    private void deposit(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        Long accountId =
                parseLong(req.getParameter("accountId"));

        BigDecimal montant =
                parseBigDecimal(req.getParameter("montant"));

        String description =
                req.getParameter("description");

        User user =
                (User) req.getSession()
                        .getAttribute("currentUser");

        if (user == null) {
            resp.sendRedirect(
                    req.getContextPath() + "/auth/login"
            );
            return;
        }

        try {
            operationService.deposit(
                    accountId,
                    user.getId(),
                    montant,
                    description
            );

            resp.sendRedirect(
                    req.getContextPath() +
                            "/operations?accountId=" +
                            accountId
            );

        } catch (Exception e) {

            req.setAttribute("error", e.getMessage());

            try {
                req.setAttribute(
                        "account",
                        accountDAO.findAccountById(accountId)
                );
            } catch (Exception ignored) {
            }

            req.setAttribute(
                    "montant",
                    req.getParameter("montant")
            );

            req.setAttribute(
                    "description",
                    description
            );

            req.getRequestDispatcher(
                    "/WEB-INF/views/operations/deposit.jsp"
            ).forward(req, resp);
        }
    }

    private void withdraw(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        Long accountId =
                parseLong(req.getParameter("accountId"));

        BigDecimal montant =
                parseBigDecimal(req.getParameter("montant"));

        String description =
                req.getParameter("description");

        User user =
                (User) req.getSession()
                        .getAttribute("currentUser");

        if (user == null) {
            resp.sendRedirect(
                    req.getContextPath() + "/auth/login"
            );
            return;
        }

        try {
            operationService.withdraw(
                    accountId,
                    user.getId(),
                    montant,
                    description
            );

            resp.sendRedirect(
                    req.getContextPath() +
                            "/operations?accountId=" +
                            accountId
            );

        } catch (Exception e) {

            req.setAttribute("error", e.getMessage());

            try {
                req.setAttribute(
                        "account",
                        accountDAO.findAccountById(accountId)
                );
            } catch (Exception ignored) {
            }

            req.setAttribute(
                    "montant",
                    req.getParameter("montant")
            );

            req.setAttribute(
                    "description",
                    description
            );

            req.getRequestDispatcher(
                    "/WEB-INF/views/operations/withdraw.jsp"
            ).forward(req, resp);
        }
    }

    private void transfer(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        Long sourceAccountId =
                parseLong(req.getParameter("sourceAccountId"));

        Long destinationAccountId =
                parseLong(req.getParameter("destinationAccountId"));

        BigDecimal montant =
                parseBigDecimal(req.getParameter("montant"));

        String description =
                req.getParameter("description");

        User user =
                (User) req.getSession()
                        .getAttribute("currentUser");

        if (user == null) {
            resp.sendRedirect(
                    req.getContextPath() + "/auth/login"
            );
            return;
        }

        try {
            operationService.transfer(
                    sourceAccountId,
                    destinationAccountId,
                    user.getId(),
                    montant,
                    description
            );

            resp.sendRedirect(
                    req.getContextPath() +
                            "/operations?accountId=" +
                            sourceAccountId
            );

        } catch (Exception e) {

            req.setAttribute("error", e.getMessage());
            req.setAttribute(
                    "sourceAccountId",
                    sourceAccountId
            );
            req.setAttribute(
                    "destinationAccountId",
                    destinationAccountId
            );
            req.setAttribute(
                    "montant",
                    req.getParameter("montant")
            );
            req.setAttribute(
                    "description",
                    description
            );
            req.setAttribute(
                    "accounts",
                    accountDAO.listAllAccounts()
            );

            req.getRequestDispatcher(
                    "/WEB-INF/views/operations/transfer.jsp"
            ).forward(req, resp);
        }
    }

    private void showDetails(
            HttpServletRequest req,
            HttpServletResponse resp,
            Long id
    ) throws ServletException, IOException {

        try {
            Operation operation =
                    operationService.findById(id);

            req.setAttribute(
                    "operation",
                    operation
            );

            req.getRequestDispatcher(
                    "/WEB-INF/views/operations/details.jsp"
            ).forward(req, resp);

        } catch (EntityNotFoundException e) {
            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Opération introuvable."
            );
        }
    }

    private void exportCsv(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws IOException {

        String accountIdParam =
                req.getParameter("accountId");

        if (accountIdParam == null ||
                accountIdParam.isBlank()) {
            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Compte obligatoire."
            );
            return;
        }

        Long accountId;

        try {
            accountId =
                    Long.parseLong(accountIdParam);
        } catch (NumberFormatException e) {
            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiant du compte invalide."
            );
            return;
        }

        List<Operation> operations =
                operationService.getAllAccountOperations(
                        accountId
                );

        resp.setContentType(
                "text/csv; charset=UTF-8"
        );

        resp.setHeader(
                "Content-Disposition",
                "attachment; filename=\"operations-compte-" +
                        accountId +
                        ".csv\""
        );

        var writer = resp.getWriter();

        writer.write('\uFEFF');

        writer.println(
                "Date;Reference;Type;Montant;Description"
        );

        for (Operation operation : operations) {

            String description =
                    operation.getDescription() == null
                            ? ""
                            : operation.getDescription()
                            .replace(";", ",")
                            .replace("\n", " ")
                            .replace("\r", " ");

            writer.println(
                    csv(operation.getDateOperation().toString()) + ";" +
                            csv(operation.getReference()) + ";" +
                            csv(operation.getType().name()) + ";" +
                            csv(operation.getMontant().toString()) + ";" +
                            csv(description)
            );
        }

        writer.flush();
    }

    private void generatePdf(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws IOException {

        String accountIdParam =
                req.getParameter("accountId");

        if (accountIdParam == null ||
                accountIdParam.isBlank()) {
            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Compte obligatoire."
            );
            return;
        }

        Long accountId;

        try {
            accountId =
                    Long.parseLong(accountIdParam);
        } catch (NumberFormatException e) {
            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiant de compte invalide."
            );
            return;
        }

        Account account;

        try {
            account =
                    accountDAO.findAccountById(accountId);
        } catch (EntityNotFoundException e) {
            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Compte introuvable."
            );
            return;
        }

        List<Operation> operations =
                operationService.getAllAccountOperations(
                        accountId
                );

        resp.setContentType("application/pdf");

        resp.setHeader(
                "Content-Disposition",
                "attachment; filename=releve-" +
                        account.getNumeroCompte() +
                        ".pdf"
        );

        Document document = new Document();

        try {
            PdfWriter.getInstance(
                    document,
                    resp.getOutputStream()
            );

            document.open();

            Font titleFont =
                    new Font(
                            Font.HELVETICA,
                            18,
                            Font.BOLD
                    );

            Font subtitleFont =
                    new Font(
                            Font.HELVETICA,
                            14,
                            Font.BOLD
                    );

            Font headerFont =
                    new Font(
                            Font.HELVETICA,
                            9,
                            Font.BOLD
                    );

            Font normalFont =
                    new Font(
                            Font.HELVETICA,
                            9
                    );

            Paragraph title =
                    new Paragraph(
                            "MICROBANK MANAGER",
                            titleFont
                    );

            title.setAlignment(
                    Paragraph.ALIGN_CENTER
            );

            document.add(title);

            Paragraph subtitle =
                    new Paragraph(
                            "RELEVE DE COMPTE",
                            subtitleFont
                    );

            subtitle.setAlignment(
                    Paragraph.ALIGN_CENTER
            );

            document.add(subtitle);

            document.add(
                    new Paragraph(" ")
            );

            document.add(
                    new Paragraph(
                            "Client : " +
                                    account.getClient().getPrenom() +
                                    " " +
                                    account.getClient().getNom(),
                            normalFont
                    )
            );

            document.add(
                    new Paragraph(
                            "Numero de compte : " +
                                    account.getNumeroCompte(),
                            normalFont
                    )
            );

            document.add(
                    new Paragraph(
                            "Type : " +
                                    account.getType(),
                            normalFont
                    )
            );

            document.add(
                    new Paragraph(
                            "Statut : " +
                                    account.getStatut(),
                            normalFont
                    )
            );

            document.add(
                    new Paragraph(
                            "Solde actuel : " +
                                    account.getSolde() +
                                    " FCFA",
                            normalFont
                    )
            );

            document.add(
                    new Paragraph(" ")
            );

            PdfPTable table =
                    new PdfPTable(5);

            table.setWidthPercentage(100);

            table.setWidths(
                    new float[]{
                            2.2f,
                            2.2f,
                            1.5f,
                            2f,
                            3f
                    }
            );

            table.addCell(
                    new PdfPCell(
                            new Phrase(
                                    "Date",
                                    headerFont
                            )
                    )
            );

            table.addCell(
                    new PdfPCell(
                            new Phrase(
                                    "Reference",
                                    headerFont
                            )
                    )
            );

            table.addCell(
                    new PdfPCell(
                            new Phrase(
                                    "Type",
                                    headerFont
                            )
                    )
            );

            table.addCell(
                    new PdfPCell(
                            new Phrase(
                                    "Montant",
                                    headerFont
                            )
                    )
            );

            table.addCell(
                    new PdfPCell(
                            new Phrase(
                                    "Description",
                                    headerFont
                            )
                    )
            );

            BigDecimal totalDepots =
                    BigDecimal.ZERO;

            BigDecimal totalRetraits =
                    BigDecimal.ZERO;

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "dd/MM/yyyy HH:mm"
                    );

            for (Operation operation : operations) {

                table.addCell(
                        new PdfPCell(
                                new Phrase(
                                        operation.getDateOperation()
                                                .format(formatter),
                                        normalFont
                                )
                        )
                );

                table.addCell(
                        new PdfPCell(
                                new Phrase(
                                        operation.getReference(),
                                        normalFont
                                )
                        )
                );

                table.addCell(
                        new PdfPCell(
                                new Phrase(
                                        operation.getType().name(),
                                        normalFont
                                )
                        )
                );

                table.addCell(
                        new PdfPCell(
                                new Phrase(
                                        operation.getMontant()
                                                .toString() +
                                                " FCFA",
                                        normalFont
                                )
                        )
                );

                String description =
                        operation.getDescription();

                if (description == null) {
                    description = "";
                }

                table.addCell(
                        new PdfPCell(
                                new Phrase(
                                        description,
                                        normalFont
                                )
                        )
                );

                if (operation.getType() ==
                        Operation.Type.DEPOT) {

                    totalDepots =
                            totalDepots.add(
                                    operation.getMontant()
                            );
                }

                if (operation.getType() ==
                        Operation.Type.RETRAIT) {

                    totalRetraits =
                            totalRetraits.add(
                                    operation.getMontant()
                            );
                }
            }

            document.add(table);

            document.add(
                    new Paragraph(" ")
            );

            document.add(
                    new Paragraph(
                            "Total des depots : " +
                                    totalDepots +
                                    " FCFA",
                            normalFont
                    )
            );

            document.add(
                    new Paragraph(
                            "Total des retraits : " +
                                    totalRetraits +
                                    " FCFA",
                            normalFont
                    )
            );

            document.add(
                    new Paragraph(
                            "Nombre d'operations : " +
                                    operations.size(),
                            normalFont
                    )
            );

        } catch (Exception e) {
            throw new IOException(
                    "Erreur lors de la generation du PDF.",
                    e
            );
        } finally {
            document.close();
        }
    }

    private String csv(String value) {
        if (value == null) {
            return "";
        }

        return "\"" +
                value.replace("\"", "\"\"") +
                "\"";
    }

    private Long parseLong(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private BigDecimal parseBigDecimal(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}