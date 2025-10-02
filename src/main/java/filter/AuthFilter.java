package filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String role = (session != null) ? (String) session.getAttribute("role") : null;
        String uri = req.getRequestURI();

        if (role == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        if (uri.contains("/admin") && !"admin".equals(role)) {
            resp.sendRedirect("login.jsp");
            return;
        }

        if (uri.contains("/user") && !"user".equals(role)) {
            resp.sendRedirect("login.jsp");
            return;
        }

        chain.doFilter(request, response);
    }
}
