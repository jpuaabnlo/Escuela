import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/usuariosdb?useSSL=false&serverTimezone=UTC";

    public static Connection conectar(String user, String password) {
        try {
            // Cargar el driver JDBC (sigue siendo necesario)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Usar las credenciales pasadas como argumento
            Connection conn = DriverManager.getConnection(URL, user, password); 
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC no encontrado.");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            // Este error capturará problemas de credenciales incorrectas
            System.err.println("Error al conectar con la base de datos (credenciales o BD incorrectas):");
            e.printStackTrace();
            return null;
        }
    }
    
}
