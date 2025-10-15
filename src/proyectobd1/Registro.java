import javax.swing.*;
import java.awt.*;
import proyectobd1.DatosDeSesion;

public class Registro extends JFrame {
    private JTextField tfNombre, tfApellido, tfEmail;
    private JPasswordField pfPassword;
    private final DatosDeSesion sesion;

    public Registro(DatosDeSesion sesion) {
        this.sesion=sesion;
        setTitle("Registrar Usuario");
        setSize(400,260);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(5,2,8,8));
        form.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        form.add(new JLabel("Nombre:"));
        tfNombre = new JTextField();
        form.add(tfNombre);

        form.add(new JLabel("Apellido:"));
        tfApellido = new JTextField();
        form.add(tfApellido);

        form.add(new JLabel("Email:"));
        tfEmail = new JTextField();
        form.add(tfEmail);

        form.add(new JLabel("Contraseña:"));
        pfPassword = new JPasswordField();
        form.add(pfPassword);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        form.add(btnGuardar);
        form.add(btnCancelar);

        add(form, BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> guardarUsuario());
        btnCancelar.addActionListener(e -> this.dispose());
    }

    private void guardarUsuario() {
        GuardarUsuario dao = new GuardarUsuario();
        String nombre = tfNombre.getText().trim();
        String apellido = tfApellido.getText().trim();
        String email = tfEmail.getText().trim();
        String pass = new String(pfPassword.getPassword());

        if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Hashear la contraseña
        String hash = Encriptacion.generarSha256(pass);

        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setApellido(apellido);
        u.setEmail(email);
        u.setPasswordHash(hash);

        boolean ok = dao.registrar(u,sesion.getUsuarioDB(),sesion.getPasswordDB());
        if (ok) {
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar usuario (revisa consola).", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
