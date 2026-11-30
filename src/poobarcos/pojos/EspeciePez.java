package poobarcos.pojos;

import poobarcos.clases.Validar;

public class EspeciePez {

    private String nombreEspecie;

    public EspeciePez() {
    }

    public EspeciePez(String nombreEspecie) {
        if (Validar.validarTexto(nombreEspecie)) {
            this.nombreEspecie = nombreEspecie;
        }
    }

    public String getNombreEspecie() {
        return nombreEspecie;
    }

    public void setNombreEspecie(String nombreEspecie) {
        if (Validar.validarTexto(nombreEspecie)) {
            this.nombreEspecie = nombreEspecie;
        }
    }

    @Override
    public String toString() {
        return "EspeciePez{" + "nombreEspecie=" + nombreEspecie + '}';
    }
}
