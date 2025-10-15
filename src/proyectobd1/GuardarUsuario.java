import java.sql.*;
import java.util.ArrayList;
import java.sql.Connection;

public class GuardarUsuario {

    public boolean registrar(Usuario u, String user, String password) {
        String sql = "INSERT INTO usuarios (nombre, apellido, email, password_hash) VALUES (?,?,?,?)";
        
        try (Connection conn = Conexion.conectar(user, password); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPasswordHash()); 
            
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            System.err.println("Error al registrar usuario: ");
            e.printStackTrace();
            return false;
        }
    }

    
    public ArrayList<Usuario> listar(String user, String password) {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, email, password_hash FROM usuarios";
        
        try (Connection conn = Conexion.conectar(user, password); 
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setApellido(rs.getString("apellido"));
                u.setEmail(rs.getString("email"));
                u.setPasswordHash(rs.getString("password_hash"));
                lista.add(u);
            }
        } catch (Exception e) {
            System.err.println("Error al listar usuarios: ");
            e.printStackTrace();
        }
        return lista;
    }
    
    public Usuario obtenerUsuario(String email, String dbUser, String dbPassword) {
    String sql = "SELECT id, nombre, apellido, email, password_hash FROM usuarios WHERE email = ?";
    Usuario u = null;
    
    try (Connection conn = Conexion.conectar(dbUser, dbPassword); 
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, email);
        
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setApellido(rs.getString("apellido"));
                u.setEmail(rs.getString("email"));
                u.setPasswordHash(rs.getString("password_hash")); 
            }
        }
    } catch (Exception e) {
        System.err.println("Error al obtener usuario por email: ");
        e.printStackTrace();
    }
    return u;
}
}
