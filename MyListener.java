import jakarta.servlet.http.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import jakarta.servlet.*;



public class MyListener implements ServletContextListener{
    private Connection conn;
    public void contextInitialized(ServletContextEvent e){
        ServletContext ct = super.getServletContext();
        String dbUrl = ct.getInitParameter("dbUrl");
        String username = ct.getInitParameter("username");
        String password = ct.getInitParameter("password");
            try{
                conn=DriverManager.getConnection(dbUrl,username,password);
            }catch(SQLException ex){
                System.out.println("Exception in init:"+ex.getMessage());
                throw new ServletException(ex.getMessage());
            }
    }
    
    public void contextDestroyed(ServletContextEvent e){
        try{
                conn.close();
            }catch(SQLException ex) {
                System.out.println("Exception in destroy:"+ex.getMessage());
            }
            
    }
}
