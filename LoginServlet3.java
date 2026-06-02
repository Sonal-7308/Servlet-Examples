import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;


public class LoginServlet3 extends HttpServlet{
        private Connection conn;
        private PreparedStatement ps;

        public void init() throws ServletException {
            ServletContext ct = super.getServletContext();
            ServletConfig cfg = super.getServletConfig();
            String dbUrl = ct.getInitParameter("dbUrl");
            String username = ct.getInitParameter("username");
            String password = ct.getInitParameter("password");
            String qry = cfg.getInitParameter("qry");
            try{
                conn=DriverManager.getConnection(dbUrl,username,password);
                ps=conn.prepareStatement(qry);
            }catch(SQLException ex){
                System.out.println("Exception in init:"+ex.getMessage());
                throw new ServletException(ex.getMessage());
            }
        }
        protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws IOException, ServletException{
            resp.setContentType("text/html");
            PrintWriter pw = resp.getWriter();
            pw.println("<html");
            pw.println("<head><title>Login Result</title><head>");
            pw.println("<body>");
            String uid=req.getParameter("uid");
            String pwd=req.getParameter("pwd");
            try{
                ps.setString(1,uid);
                ps.setString(2,pwd);
                ResultSet rs = ps.executeQuery();
                if(rs.next()) {
                    String username = rs.getString(1);
                    pw.println("<p>Welcome "+username+", to our website!</p>");
                    pw.println("<p>Enjoy surfing!</p>");
                
                }else{
                    pw.println("<p>Sorry! you cannot login</p>");
                    pw.println("<p>Invalid userid/password!</p>");
                    pw.println("<a href='signin.html'>Try again</a>");
                    pw.println("<a href='signup.html'>New User</a>");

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
