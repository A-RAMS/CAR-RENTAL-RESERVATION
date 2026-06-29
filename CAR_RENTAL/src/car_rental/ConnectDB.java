/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package car_rental;

/**
 *
 * @author Tiger
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author maithili
 */
public class ConnectDB{
    Connection conn  = null;
    
 

 /* public Connect()
  {
  
    try
    {
        // create a connection to the database
                      System.out.println("Connection");

        Class.forName("com.mysql.jdbc.Driver"); 
              System.out.println("Connection");

        conn = (Connection) DriverManager.getConnection(url, user, password);
              System.out.println("Connection");
System.out.println("Connection Established");
          System.out.println("Connection");
}
    catch( Exception e )
    {
      System.out.println("Connection Failed");
      e.printStackTrace();
    }
  }*/
  public ConnectDB(){
try {
    // db parameters - ptest is the name of the database
    String url       = "jdbc:mysql://localhost:3306/car_rental_database";
    String user      = "root";
    String password  = "rama";
   
    // create a connection to the database
   Class.forName("com.mysql.cj.jdbc.Driver");
    conn = DriverManager.getConnection(url, user, password);

} catch(SQLException e) {
   System.out.println(e.getMessage());
}       catch (ClassNotFoundException ex) {
            Logger.getLogger(ConnectDB.class.getName()).log(Level.SEVERE, null, ex);
        }
  }

  public Connection myconnection(){
          return conn;
  }
  /**************************************function******************/
 


}
