package poobarcos.clases;

import java.util.ArrayList;
import java.util.List;
import poobarcos.pojos.Usuario;

public class InicioSesion {

    private Usuario usuarioActual;
    private List<Usuario> usuarios;

    public InicioSesion() {
        this.usuarios = new ArrayList<>();
    }

    public InicioSesion(List<Usuario> usuarios) {
        this.usuarios = usuarios != null ? usuarios : new ArrayList<>();
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios != null ? usuarios : new ArrayList<>();
    }

    public boolean iniciarSesion(String nombre, String contrasena) {
        if (!Validar.validarTexto(nombre) || !Validar.validarTexto(contrasena)) {
            return false;
        }
        if (this.usuarios == null) {
            return false;
        }
        for (Usuario usuario : this.usuarios) {
            if (usuario != null
                    && nombre.equals(usuario.getNombreUsuario())
                    && contrasena.equals(usuario.getContrasena())) {
                this.usuarioActual = usuario;
                return true;
            }
        }
        return false;
    }

    public void cerrarSesion() {
        this.usuarioActual = null;
    }
}
