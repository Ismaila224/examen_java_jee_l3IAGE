package sn.iage.isi.examenmicrofinance.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.iage.isi.examenmicrofinance.service.AccountService;
import sn.iage.isi.examenmicrofinance.service.ClientService;
import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private final ClientService clientService = new ClientService();

    private final AccountService accountService = new AccountService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        int totalClients = clientService.countAll();
        int totalContes = accountService.countAll();
        req.setAttribute("totalClients", totalClients);
        req.setAttribute("totalContes", totalContes);
        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }
}