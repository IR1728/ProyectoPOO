package poobarcos.clases;

import java.util.ArrayList;
import java.util.List;
import poobarcos.pojos.Puerto;

public class GestorPuertos {

    private List<Puerto> puertos;

    public GestorPuertos() {
        this.puertos = new ArrayList<>();
    }

    public List<Puerto> getPuertos() {
        return puertos;
    }

    public boolean registrar(Puerto puerto) {
        if (puerto == null
                || puerto.getCodigo() == null
                || !Validar.numeroPositivo(puerto.getCodigo())
                || !Validar.numeroEntero(puerto.getCodigo())
                || !Validar.validarTexto(puerto.getNombre())
                || !Validar.validarTexto(puerto.getCiudad())
                || !Validar.validarTexto(puerto.getPais())) {
            return false;
        }
        if (consultarPuerto(puerto.getCodigo()) != null) {
            return false;
        }
        this.puertos.add(puerto);
        return true;
    }

    public Puerto consultarPuerto(Integer codigo) {
        if (codigo == null
                || !Validar.numeroPositivo(codigo)
                || !Validar.numeroEntero(codigo)) {
            return null;
        }
        for (Puerto puerto : this.puertos) {
            if (codigo.equals(puerto.getCodigo())) {
                return puerto;
            }
        }
        return null;
    }

    public boolean modificarPuerto(Puerto puerto) {
        if (puerto == null
                || puerto.getCodigo() == null
                || !Validar.numeroPositivo(puerto.getCodigo())
                || !Validar.numeroEntero(puerto.getCodigo())
                || !Validar.validarTexto(puerto.getNombre())
                || !Validar.validarTexto(puerto.getCiudad())
                || !Validar.validarTexto(puerto.getPais())) {
            return false;
        }
        for (int i = 0; i < this.puertos.size(); i++) {
            if (puerto.getCodigo().equals(this.puertos.get(i).getCodigo())) {
                this.puertos.set(i, puerto);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPuerto(Puerto puerto) {
        if (puerto == null || puerto.getCodigo() == null) {
            return false;
        }
        for (int i = 0; i < this.puertos.size(); i++) {
            if (puerto.getCodigo().equals(this.puertos.get(i).getCodigo())) {
                this.puertos.remove(i);
                return true;
            }
        }
        return false;
    }
}
