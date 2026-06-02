import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;


public class RegistrationServlet4 extends HttpServlet{
        private Connection conn;
        private PreparedStatement ps;

        public void init() throws ServletException {
            ServletContext ct = super.getServletContext();
            ServletConfig cfg = super.getServletConfig();
            String qry = cfg.getInitParameter("qry");
            try{
                conn=(Connection)ct.getAttribute("conn");
                if(conn!=null){
                    ps=conn.prepareStatement(qry);
                }else{
                    throw new SQLException();
                }
            }catch(SQLException ex){
                System.out.println("Exception in init:"+ex.getMessage());
                throw new ServletException(ex.getMessage());
            }
        }
        protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws IOException, ServletException{
            resp.setContentType("text/html");
            PrintWriter pw = resp.getWriter();
            pw.println("<html");
            pw.println("<head><title>Login Result</title></head>");
            pw.println("<body>");
            String uid=req.getParameter("uid");
            String uname= req.getParameter("uname");
            String pwd=req.getParameter("pwd");
            try{
                ps.setString(1,uid);
                ps.setString(2, uname);
                ps.setString(3,pwd);
                int count = ps.executeUpdate();
                if (count== 1) {
                    pw.println("<p>Thank you " + uname + ", for registering with us!</p>");
                    pw.println("<p>You can now <a href='signin.html'>Login</a></p>");
                }else{
                    pw.println("<p>Sorry! Registration</p>");
                    pw.println("<a href='signup.html'>Try again</a>");
                }
            }catch(SQLException ex){
                    pw.println("<p>Server is experiencing some issues!</p>");
                    pw.println("<p>Try again later!</p>");
                    System.out.println("Exception in doPost:"+ex.getMessage());
            }
            finally{
                pw.println("</body></html>");
            }

        }

        public void destroy() {
            try{
                conn.close();
            }catch(SQLException ex) {
                System.out.println("Exception in destroy:"+ex.getMessage());
            }
        }
}
