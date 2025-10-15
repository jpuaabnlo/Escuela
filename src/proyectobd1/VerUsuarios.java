import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import proyectobd1.DatosDeSesion;

public class VerUsuarios extends JFrame {
    private final DatosDeSesion sesion;
    
    public VerUsuarios(DatosDeSesion sesion) {
        this.sesion=sesion;
        
        setTitle("Lista de Usuarios");
        setSize(700,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columnas = {"ID", "Nombre", "Apellido", "Email", "password_hash"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        GuardarUsuario dao = new GuardarUsuario();
        ArrayList<Usuario> lista = dao.listar(sesion.getUsuarioDB(), sesion.getPasswordDB());
        for (Usuario u : lista) {
            Object[] fila = {u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getPasswordHash()};
            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);
    }
}
