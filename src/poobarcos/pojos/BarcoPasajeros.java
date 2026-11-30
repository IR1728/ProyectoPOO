package poobarcos.pojos;

import java.util.Date;
import poobarcos.clases.Validar;

public class BarcoPasajeros extends Barco {

    private Integer capacidadPasajeros;
    private Integer numeroPisos;
    private String claseViaje;

    public BarcoPasajeros() {
        super();
    }

    public BarcoPasajeros(Integer matricula, String bandera, String nombre, Integer pesoTon, Date fechaBotadura,
            Integer capacidadPasajeros, Integer numeroPisos, String claseViaje) {
        super(matricula, bandera, nombre, pesoTon, fechaBotadura);
        if (capacidadPasajeros != null
                && Validar.numeroPositivo(capacidadPasajeros)
                && Validar.numeroEntero(capacidadPasajeros)) {
            this.capacidadPasajeros = capacidadPasajeros;
        }
        if (numeroPisos != null
                && Validar.numeroPositivo(numeroPisos)
                && Validar.numeroEntero(numeroPisos)) {
            this.numeroPisos = numeroPisos;
        }
        if (Validar.validarTexto(claseViaje)) {
            this.claseViaje = claseViaje;
        }
    }

    public Integer getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(Integer capacidadPasajeros) {
        if (capacidadPasajeros != null
                && Validar.numeroPositivo(capacidadPasajeros)
                && Validar.numeroEntero(capacidadPasajeros)) {
            this.capacidadPasajeros = capacidadPasajeros;
        }
    }

    public Integer getNumeroPisos() {
        return numeroPisos;
    }

    public void setNumeroPisos(Integer numeroPisos) {
        if (numeroPisos != null
                && Validar.numeroPositivo(numeroPisos)
                && Validar.numeroEntero(numeroPisos)) {
            this.numeroPisos = numeroPisos;
        }
    }

    public String getClaseViaje() {
        return claseViaje;
    }

    public void setClaseViaje(String claseViaje) {
        if (Validar.validarTexto(claseViaje)) {
            this.claseViaje = claseViaje;
        }
    }

    @Override
    public boolean validarCapacidadTransaccion(Double cantidad) {
        return cantidad != null
                && Validar.numeroPositivo(cantidad)
                && Validar.numeroEntero(cantidad)
                && this.capacidadPasajeros != null
                && cantidad <= this.capacidadPasajeros;
    }

    @Override
    public String toString() {
        return "BarcoPasajeros{"
                + "matricula=" + getMatricula()
                + ", nombre=" + getNombre()
                + ", capacidadPasajeros=" + capacidadPasajeros
                + ", numeroPisos=" + numeroPisos
                + ", claseViaje=" + claseViaje
                + '}';
    }
}
