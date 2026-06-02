import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

import jakarta.servlet.http.*;
import jakarta.servlet.*;

public class HobbyServlet extends HttpServlet{
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        resp.setContentType("text/html");
        PrintWriter pw = resp.getWriter();
        String name = req.getParameter("username");
        String gender = req.getParameter("gender");
        String[] hobbies = req.getParameterValues("hobbies");
        pw.println("<html>");
        pw.println("<head><title>Hobbies App</title>");
        
        pw.println("<p><b>Your Username:</b>"+name+"</p>");
        pw.println("<p><b>Your Gender:</b>"+gender+ "</p>");
        String str="";
        for(String hobby:hobbies){
            str=str+hobby+",";
        }
        pw.println("<p><b>Your Hobbies:</b>"+str+"</p>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();
    }
}

    

