package db;
import java.sql.*;

public class MyConnection
{
   public static Connection connection=null;
   public static Connection getConnection()
   {
       try {
           Class.forName("com.mysql.cj.jdbc.Driver");
          connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/filehider?useSSL=false","root","palak");
       } catch (ClassNotFoundException | SQLException e) {
           throw new RuntimeException(e);
       }
       System.out.println("connection is done");
       return connection;
   }
   public static void closeConnection()
   {
      if(connection!=null)
      {
         try
         {
            connection.close();
         }
         catch(SQLException e)
         {
            e.printStackTrace();
         }
      }
   }

}
