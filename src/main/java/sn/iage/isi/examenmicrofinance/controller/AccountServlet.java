package sn.iage.isi.examenmicrofinance.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.iage.isi.examenmicrofinance.model.Account;
import sn.iage.isi.examenmicrofinance.model.Client;
import sn.iage.isi.examenmicrofinance.service.AccountService;
import sn.iage.isi.examenmicrofinance.service.ClientService;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/accounts/*")
public class AccountServlet extends HttpServlet {

    private final AccountService accountService = new AccountService();

    private final ClientService clientService = new ClientService();


    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String pathInfo = req.getPathInfo();

        System.out.println("Path Info: " + pathInfo);

        if (pathInfo == null ||
                pathInfo.equals("/")) {

            listAccounts(req, resp);

        }
        else if (pathInfo.equals("/new")) {

            showForm(req, resp);

        }

        else {

            String[] parts = pathInfo.split("/");

            if (parts.length == 3 && parts[2].equals("edit")) {

                try {

                    Long id =
                            Long.parseLong(parts[1]);

                    Account account =
                            accountService.findById(id);

                    showForm(
                            req,
                            resp,
                            account
                    );

                } catch (NumberFormatException e) {

                    resp.sendError(
                            HttpServletResponse.SC_BAD_REQUEST
                    );

                } catch (EntityNotFoundException e) {

                    resp.sendError(
                            HttpServletResponse.SC_NOT_FOUND
                    );
                }

            }

            else if (parts.length == 2) {

                try {

                    Long id =
                            Long.parseLong(parts[1]);

                    showDetails(
                            req,
                            resp,
                            id
                    );

                } catch (NumberFormatException e) {

                    resp.sendError(
                            HttpServletResponse.SC_BAD_REQUEST
                    );
                }

            }

            else {

                resp.sendError(
                        HttpServletResponse.SC_NOT_FOUND
                );
            }
        }
    }


    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String pathInfo =
                req.getPathInfo();

        if (pathInfo == null ||
                pathInfo.equals("/")) {

            createAccount(
                    req,
                    resp
            );

        }

        else {

            String[] parts =
                    pathInfo.split("/");

            if (parts.length == 3) {

                try {

                    Long id =
                            Long.parseLong(parts[1]);

                    switch (parts[2]) {

                        case "update":

                            updateAccount(
                                    req,
                                    resp,
                                    id
                            );

                            break;


                        case "delete":

                            deleteAccount(
                                    req,
                                    resp,
                                    id
                            );

                            break;


                        default:

                            resp.sendError(
                                    HttpServletResponse.SC_NOT_FOUND
                            );
                    }

                } catch (NumberFormatException e) {

                    resp.sendError(
                            HttpServletResponse.SC_BAD_REQUEST
                    );
                }

            } else {

                resp.sendError(
                        HttpServletResponse.SC_NOT_FOUND
                );
            }
        }
    }

    private void listAccounts(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String search = req.getParameter("search");


        String pageParam = req.getParameter("page");

        int page = 1;


        if (pageParam != null &&
                !pageParam.isBlank()) {

            try {

                page = Math.max(
                        1,
                        Integer.parseInt(pageParam)
                );

            } catch (NumberFormatException ignored) {

                page = 1;
            }
        }


        List<Account> accounts =
                accountService.search(
                        search,
                        page
                );


        long totalAccounts =
                accountService.countSearch(
                        search
                );


        int totalPages =
                (int) Math.max(
                        1,
                        Math.ceil(
                                totalAccounts / 5.0
                        )
                );


        req.setAttribute(
                "accounts",
                accounts
        );

        req.setAttribute(
                "search",
                search
        );

        req.setAttribute(
                "currentPage",
                page
        );

        req.setAttribute(
                "totalPages",
                totalPages
        );

        req.setAttribute(
                "totalAccounts",
                totalAccounts
        );


        req.getRequestDispatcher(
                "/WEB-INF/views/accounts/list.jsp"
        ).forward(req, resp);
    }

    private void showForm(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        List<Client> clients =
                clientService.findAll();


        req.setAttribute(
                "clients",
                clients
        );


        req.setAttribute(
                "account",
                new Account()
        );


        req.getRequestDispatcher(
                "/WEB-INF/views/accounts/form.jsp"
        ).forward(req, resp);
    }

    private void showForm(
            HttpServletRequest req,
            HttpServletResponse resp,
            Account account
    ) throws ServletException, IOException {

        List<Client> clients =
                clientService.findAll();


        req.setAttribute(
                "clients",
                clients
        );


        req.setAttribute(
                "account",
                account
        );


        req.getRequestDispatcher(
                "/WEB-INF/views/accounts/form.jsp"
        ).forward(req, resp);
    }

    private void showDetails(
            HttpServletRequest req,
            HttpServletResponse resp,
            Long id
    ) throws ServletException, IOException {

        try {

            Account account =
                    accountService.findById(id);


            req.setAttribute(
                    "account",
                    account
            );


            req.getRequestDispatcher(
                    "/WEB-INF/views/accounts/details.jsp"
            ).forward(req, resp);

        } catch (EntityNotFoundException e) {

            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND
            );
        }
    }

    private void createAccount(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws IOException {

        try {

            Long clientId =
                    Long.parseLong(
                            req.getParameter("clientId")
                    );


            Account.Type type =
                    Account.Type.valueOf(
                            req.getParameter("type")
                    );


            String depotParam =
                    req.getParameter("depotInitial");


            BigDecimal depotInitial =
                    depotParam == null ||
                            depotParam.isBlank()
                            ? BigDecimal.ZERO
                            : new BigDecimal(depotParam);


            accountService.createAccount(
                    clientId,
                    type,
                    depotInitial
            );


            resp.sendRedirect(
                    req.getContextPath() +
                            "/accounts"
            );

        } catch (IllegalArgumentException e) {

            req.setAttribute(
                    "error",
                    e.getMessage()
            );

            req.setAttribute(
                    "clients",
                    clientService.findAll()
            );

            req.setAttribute(
                    "account",
                    new Account()
            );

        }
    }


    private void updateAccount(
            HttpServletRequest req,
            HttpServletResponse resp,
            Long id
    ) throws IOException {

        try {

            Account account =
                    new Account();


            account.setType(
                    Account.Type.valueOf(
                            req.getParameter("type")
                    )
            );


            account.setStatut(
                    Account.Statut.valueOf(
                            req.getParameter("statut")
                    )
            );


            accountService.updateAccount(id, account);


            resp.sendRedirect(req.getContextPath() + "/accounts");

        } catch (EntityNotFoundException e) {

            resp.sendError(HttpServletResponse.SC_NOT_FOUND);

        } catch (IllegalArgumentException e) {

            req.setAttribute("error", e.getMessage());

            req.setAttribute("account", accountService.findById(id));

            req.setAttribute("clients", clientService.findAll());


        }
    }

    private void deleteAccount(
            HttpServletRequest req,
            HttpServletResponse resp,
            Long id
    ) throws IOException {

        try {

            accountService.deleteAccount(id);

        } catch (EntityNotFoundException e) {

            resp.sendError(HttpServletResponse.SC_NOT_FOUND);

            return;
        }

        resp.sendRedirect(req.getContextPath() + "/accounts");
    }
}