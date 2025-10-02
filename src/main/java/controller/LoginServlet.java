package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        HttpSession session = req.getSession();

        if ("admin".equals(username) && "123".equals(password)) {
            session.setAttribute("role", "admin");
            resp.sendRedirect("admin");
        } else if ("user".equals(username) && "123".equals(password)) {
            session.setAttribute("role", "user");
            resp.sendRedirect("user");
        } else {
            resp.sendRedirect("login.jsp?error=1");
        }
    }
}
