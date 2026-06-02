import jakarta.servlet.*;
import java.io.*;
public class MyFirstServlet extends GenericServlet{
    public void service(ServletRequest req,ServletResponse resp)throws ServletException,IOException{
        resp.setContentType("text/html");
        PrintWriter pw = resp.getWriter();
        pw.println("<html>");
        pw.println("<head><title>My Servlet App</title></head>");
        pw.println("<body>");
        pw.println("<h3>Welcome to my first Java Backend Code</h3>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();
    }
}