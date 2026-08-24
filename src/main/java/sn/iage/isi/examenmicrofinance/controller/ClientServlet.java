package sn.iage.isi.examenmicrofinance.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import sn.iage.isi.examenmicrofinance.model.Client;
import sn.iage.isi.examenmicrofinance.service.ClientService;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/clients/*")
public class ClientServlet extends HttpServlet {

    private final ClientService clientService = new ClientService();

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String pathInfo = req.getPathInfo();

        System.out.println("Path Info: " + pathInfo);

        if (pathInfo == null || pathInfo.equals("/")) {

            listClients(req, resp);

        } else if (pathInfo.equals("/new")) {

            Client client = new Client();

            client.setDateCreation(LocalDate.now());

            client.setStatut(Client.Statut.ACTIF);

            showForm(req, resp, client);

        } else {

            String[] parts = pathInfo.split("/");


            if (parts.length == 3 && parts[2].equals("edit")) {

                try {

                    Long id = Long.parseLong(parts[1]);

                    Client client = clientService.findById(id);

                    showForm(req, resp, client);

                } catch (NumberFormatException e) {

                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST);

                } catch (EntityNotFoundException e) {

                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                }

            } else if (parts.length == 2) {

                try {

                    Long id = Long.parseLong(parts[1]);

                    showDetails(req, resp, id);

                } catch (NumberFormatException e) {

                    resp.sendError(
                            HttpServletResponse.SC_BAD_REQUEST
                    );
                }

            } else {

                resp.sendError(
                        HttpServletResponse.SC_NOT_FOUND);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {

        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {

            createClient(req, resp);

        } else {

            String[] parts = pathInfo.split("/");

            if (parts.length == 3) {

                try {

                    Long id = Long.parseLong(parts[1]);

                    switch (parts[2]) {

                        case "update":
                            updateClient(req, resp, id);
                            break;

                        case "delete":

                            deleteClient(req, resp, id);
                            break;

                        default:

                            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    }

                } catch (NumberFormatException e) {

                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                }

            } else {

                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        }
    }

    private void listClients(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String search = req.getParameter("search");

        String pageParam = req.getParameter("page");

        int page = 1;

        if (pageParam != null && !pageParam.isBlank()) {

            try {

                page = Math.max(1, Integer.parseInt(pageParam));

            } catch (NumberFormatException ignored) {

                page = 1;
            }
        }

        List<Client> clients = clientService.search(search, page);

        long totalClients = clientService.countSearch(search);

        int totalPages = (int) Math.max(1, Math.ceil(totalClients / 5.0));

        req.setAttribute("clients", clients);

        req.setAttribute("search", search);

        req.setAttribute("currentPage", page);

        req.setAttribute("totalPages", totalPages);

        req.setAttribute("totalClients", totalClients);

        req.getRequestDispatcher("/WEB-INF/views/clients/list.jsp").forward(req, resp);
    }

    private void showForm(
            HttpServletRequest req,
            HttpServletResponse resp,
            Client client
    ) throws ServletException, IOException
    {
        req.setAttribute("client", client);

        req.getRequestDispatcher("/WEB-INF/views/clients/form.jsp").forward(req, resp);
    }

    private void showDetails(
            HttpServletRequest req,
            HttpServletResponse resp,
            Long id
    ) throws ServletException, IOException {

        try {

            Client client = clientService.findById(id);

            req.setAttribute("client", client);

            req.getRequestDispatcher("/WEB-INF/views/clients/details.jsp").forward(req, resp);

        } catch (EntityNotFoundException e) {

            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void createClient(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws IOException {

        Client client = new Client();

        extractClient(req, client);

        clientService.createClient(client);

        resp.sendRedirect(req.getContextPath() + "/clients");
    }

    private void updateClient(
            HttpServletRequest req,
            HttpServletResponse resp,
            Long id
    ) throws IOException {

        Client client = new Client();

        extractClient(req, client);

        try {

            clientService.updateClient(id, client);

        } catch (EntityNotFoundException e) {

            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND
            );

            return;
        }

        resp.sendRedirect(req.getContextPath() + "/clients");
    }

    private void deleteClient(
            HttpServletRequest req,
            HttpServletResponse resp,
            Long id
    ) throws IOException {

        try {

            clientService.deleteClient(id);

        } catch (EntityNotFoundException e)
        {

            resp.sendError(HttpServletResponse.SC_NOT_FOUND);

            return;
        }

        resp.sendRedirect(req.getContextPath() + "/clients");
    }

    private void extractClient(HttpServletRequest req, Client client)
    {
        client.setNom(req.getParameter("nom"));

        client.setPrenom(req.getParameter("prenom"));

        String dateNaissance = req.getParameter("dateNaissance");

        if (dateNaissance != null && !dateNaissance.isBlank())
        {
            client.setDateNaissance(LocalDate.parse(dateNaissance));
        }

        client.setTelephone(req.getParameter("telephone"));

        client.setEmail(req.getParameter("email"));

        client.setAdresse(req.getParameter("adresse"));

        client.setNumeroPiece(req.getParameter("numeroPiece"));

        String dateCreation = req.getParameter("dateCreation");

        if (dateCreation != null && !dateCreation.isBlank()) {

            client.setDateCreation(LocalDate.parse(dateCreation));

        } else {

            client.setDateCreation(LocalDate.now());
        }

        String statut = req.getParameter("statut");

        if (statut != null && !statut.isBlank())
        {
            client.setStatut(Client.Statut.valueOf(statut));

        } else
        {
            client.setStatut(Client.Statut.ACTIF);
        }
    }
}