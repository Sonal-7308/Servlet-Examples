import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

import jakarta.servlet.http.*;
import jakarta.servlet.*;

public class MyDateTimeServlet extends HttpServlet{
     protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        resp.setContentType("text/html");
        PrintWriter pw = resp.getWriter();
        pw.println("<html>");
        pw.println("<head><title>My Date Time App</title>");
        pw.println("<style>h3{color:red}</style></head>");
        pw.println("<body>");
        Date today = new Date();
        pw.println("<h3>Current Date and Time:"+today+ "</h3>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();
    }
}
