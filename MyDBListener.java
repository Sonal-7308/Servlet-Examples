import jakarta.servlet.http.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import jakarta.servlet.*;



public class MyDBListener implements ServletContextListener{
    private Connection conn=null;
    public void contextInitialized(ServletContextEvent e){
        ServletContext ct = e.getServletContext();
        String dbUrl = ct.getInitParameter("dbUrl");
        String username = ct.getInitParameter("username");
        String password = ct.getInitParameter("password");
            try{
                conn=DriverManager.getConnection(dbUrl,username,password);
                System.out.println("Connection to DB Successfully opened!");
            }catch(SQLException ex){
                System.out.println("Connection could not be opened!");
                System.out.println("Exception in init:"+ex.getMessage());
            }
            finally{
                    ct.setAttribute("conn",conn);
            }    
    }
    
    public void contextDestroyed(ServletContextEvent e){
        try{
            if(conn!=null)
                conn.close();
        }catch(SQLException ex) {
            System.out.println("Exception in destroy:"+ex.getMessage());
        }
            
    }
}
