/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd1;

/**
 *
 * @author juani
 */
public class DatosDeSesion {
    private final String usuarioDB;
    private final String passwordDB;

    public DatosDeSesion(String usuarioDB, String passwordDB) {
        this.usuarioDB = usuarioDB;
        this.passwordDB = passwordDB;
    }

    public String getUsuarioDB() { return usuarioDB; }
    public String getPasswordDB() { return passwordDB; }
}
