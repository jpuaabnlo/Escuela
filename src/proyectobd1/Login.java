import java.sql.Connection;
import javax.swing.*;
import java.awt.*;
import proyectobd1.DatosDeSesion;

public class Login extends JFrame {
    private JTextField tfUser;
    private JPasswordField pfPass;
    private static final String DB_USER = "root"; 
    private static final String DB_PASS = "";
    

    public Login() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350,180);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,2,8,8));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        panel.add(new JLabel("Usuario:"));
        tfUser = new JTextField();
        panel.add(tfUser);

        panel.add(new JLabel("Contraseña:"));
        pfPass = new JPasswordField();
        panel.add(pfPass);

        JButton btnLogin = new JButton("Ingresar");
        JButton btnSalir = new JButton("Salir");
        panel.add(btnLogin);
        panel.add(btnSalir);

        add(panel, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> intentarLogin());
        btnSalir.addActionListener(e -> System.exit(0));

        pfPass.addActionListener(e -> intentarLogin());
    }

    private void intentarLogin() {
        String user = tfUser.getText().trim();
        String pass = new String(pfPass.getPassword());
        
        try (Connection conn = Conexion.conectar(user, pass)) {
            
            if (conn != null) {
                DatosDeSesion sesion = new DatosDeSesion(user, pass); 

                    SwingUtilities.invokeLater(() -> {
                    MenuPrincipal menu = new MenuPrincipal(sesion); 
                    menu.setVisible(true);
                });
                this.dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña de MySQL incorrectos.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /*private void intentarLogin() {
        String email = tfUser.getText().trim(); 
        String pass = new String(pfPass.getPassword());

        GuardarUsuario dao = new GuardarUsuario();

        Usuario usuarioBD = dao.obtenerUsuario(email, DB_USER, DB_PASS);

        if (usuarioBD != null) {
            String hashIngresado = Encriptacion.generarSha256(pass);

            if (usuarioBD.getPasswordHash().equals(hashIngresado)) {

                DatosDeSesion sesion = new DatosDeSesion(DB_USER, DB_PASS); 

                SwingUtilities.invokeLater(() -> {
                    MenuPrincipal menu = new MenuPrincipal(sesion); 
                    menu.setVisible(true);
                });
                this.dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error de Login", JOptionPane.ERROR_MESSAGE);
            }

        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error de Login", JOptionPane.ERROR_MESSAGE);
        }
    }*/

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Login l = new Login();
            l.setVisible(true);
        });
    }
}
