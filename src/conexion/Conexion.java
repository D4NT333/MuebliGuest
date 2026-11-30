package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mariadb://localhost:3306/krankenwagen";
    private static final String USER = "jaime";
    private static final String PASSWORD = "Hola123.";
    
    public static Connection conectar(){
    try{
        Connection conexion = DriverManager.getConnection(URL,USER,PASSWORD);
        System.out.println("Conexion exitosa de la BD");
        return conexion;
    
    } catch(SQLException e){
        System.out.println("No se pudo conectar a la BD " + e);
        return null;
    }   
  }
}
