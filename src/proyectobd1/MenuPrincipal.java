import javax.swing.*;
import java.awt.*;
import proyectobd1.DatosDeSesion;

public class MenuPrincipal extends JFrame {
    private final DatosDeSesion sesion;

    public MenuPrincipal(DatosDeSesion sesion){
        this.sesion = sesion;
        setTitle("Menú Principal");
        setSize(400,180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3,1,10,10));
        JPanel p = new JPanel(new FlowLayout());
        JButton btnRegistro = new JButton("Registrar usuario");
        JButton btnVer = new JButton("Ver usuarios");
        JButton btnSalir = new JButton("Salir");

        btnRegistro.addActionListener(e -> {
            Registro r = new Registro(sesion);
            r.setVisible(true);
        });

        btnVer.addActionListener(e -> {
            VerUsuarios v = new VerUsuarios(sesion);
            v.setVisible(true);
        });

        btnSalir.addActionListener(e -> System.exit(0));

        p.add(btnRegistro);
        p.add(btnVer);
        p.add(btnSalir);
        add(new JLabel("Bienvenido al panel administrador", SwingConstants.CENTER));
        add(p);
    }
}
