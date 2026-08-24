package sn.iage.isi.examenmicrofinance.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import sn.iage.isi.examenmicrofinance.dao.UserDAO;
import sn.iage.isi.examenmicrofinance.model.User;
import sn.iage.isi.examenmicrofinance.util.Tools;

import java.io.IOException;

@WebServlet("/auth/*")
public class AuthServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String path = req.getPathInfo();

        if (path == null || path.equals("/login")) {

            showLogin(req, resp);

        } else if (path.equals("/logout")) {

            logout(req, resp);

        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String path = req.getPathInfo();

        if ("/login".equals(path)) {

            login(req, resp);

        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showLogin(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session != null && session.getAttribute("currentUser") != null) {

            resp.sendRedirect(req.getContextPath() + "/dashboard");

            return;
        }

        req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);
    }

    private void login(
            HttpServletRequest req,
            HttpServletResponse resp
    ) throws ServletException, IOException {

        String login = req.getParameter("login");

        String motDePasse = req.getParameter("motDePasse");

        if (login == null || motDePasse == null || login.isBlank() || motDePasse.isBlank())
        {

            req.setAttribute("error", "Login et mot de passe requis.");

            req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);

            return;
        }

        User user = userDAO.findByLogin(login.trim());

        if (user == null) {

            req.setAttribute("error", "Login ou mot de passe incorrect.");

            req.setAttribute("login", login);

            req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);

            return;
        }


        if (!user.isActif()) {

            req.setAttribute("error", "Votre compte est désactivé.");

            req.setAttribute("login", login);

            req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);

            return;
        }

        if (!user.getMotDePasse().equals(Tools.hashPassword(motDePasse)))
        {

            req.setAttribute("error", "Login ou mot de passe incorrect.");

            req.setAttribute("login", login);

            req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);

            return;
        }

        HttpSession session = req.getSession(true);

        session.setAttribute("currentUser", user);

        session.setAttribute("userId", user.getId());

        session.setAttribute("userRole", user.getRole());

        resp.sendRedirect(req.getContextPath() + "/dashboard");
    }

    private void logout(HttpServletRequest req, HttpServletResponse resp) throws IOException
    {
        HttpSession session = req.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        resp.sendRedirect(req.getContextPath() + "/auth/login");
    }
}