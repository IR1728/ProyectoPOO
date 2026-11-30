package poobarcos.pojos;

import poobarcos.clases.Validar;

public class Usuario {

    private int idUsuario;
    private String nombreUsuario;
    private String contrasena;

    public Usuario() {
    }

    public Usuario(int idUsuario, String nombreUsuario, String contrasena) {
        if (Validar.numeroPositivo(idUsuario)) {
            this.idUsuario = idUsuario;
        }
        if (Validar.validarTexto(nombreUsuario)) {
            this.nombreUsuario = nombreUsuario;
        }
        if (Validar.validarTexto(contrasena)) {
            this.contrasena = contrasena;
        }
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        if (Validar.numeroPositivo(idUsuario)) {
            this.idUsuario = idUsuario;
        }
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        if (Validar.validarTexto(nombreUsuario)) {
            this.nombreUsuario = nombreUsuario;
        }
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        if (Validar.validarTexto(contrasena)) {
            this.contrasena = contrasena;
        }
    }

    @Override
    public String toString() {
        return "Usuario{"
                + "idUsuario=" + idUsuario
                + ", nombreUsuario=" + nombreUsuario
                + '}';
    }
}
