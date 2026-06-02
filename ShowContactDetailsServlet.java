import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import jakarta.servlet.*;


public class ShowContactDetailsServlet extends HttpServlet{
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)throws IOException, ServletException{
            resp.setContentType("text/html");
            PrintWriter pw = resp.getWriter();
            pw.println("<html");
            pw.println("<head><title>Contact Details</title></head>");
            pw.println("<body>");
            ServletConfig cfg = super.getServletConfig();//ek obect aagya
            String email=cfg.getInitParameter("emailid");
            String phone=cfg.getInitParameter("phoneno");
            pw.println("<h3>Our Contact Details</h3>");
            pw.println("<p>You can mail us at<b>"+email+"</b></p>");
            pw.println("<p>You can call us at<b>"+phone+"</b></p>");
            pw.println("</body></html>");

        }
}
