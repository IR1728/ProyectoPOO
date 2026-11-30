package poobarcos.pojos;

import java.util.Date;
import poobarcos.clases.Validar;

public class BarcoCarga extends Barco {

    private Integer capacidadContenedor;

    public BarcoCarga() {
        super();
    }

    public BarcoCarga(Integer matricula, String bandera, String nombre, Integer pesoTon, Date fechaBotadura,
            Integer capacidadContenedor) {
        super(matricula, bandera, nombre, pesoTon, fechaBotadura);
        if (capacidadContenedor != null
                && Validar.numeroPositivo(capacidadContenedor)
                && Validar.numeroEntero(capacidadContenedor)) {
            this.capacidadContenedor = capacidadContenedor;
        }
    }

    public Integer getCapacidadContenedor() {
        return capacidadContenedor;
    }

    public void setCapacidadContenedor(Integer capacidadContenedor) {
        if (capacidadContenedor != null
                && Validar.numeroPositivo(capacidadContenedor)
                && Validar.numeroEntero(capacidadContenedor)) {
            this.capacidadContenedor = capacidadContenedor;
        }
    }

    @Override
    public boolean validarCapacidadTransaccion(Double cantidad) {
        return cantidad != null
                && Validar.numeroPositivo(cantidad)
                && Validar.numeroEntero(cantidad)
                && this.capacidadContenedor != null
                && cantidad <= this.capacidadContenedor;
    }

    @Override
    public String toString() {
        return "BarcoCarga{"
                + "matricula=" + getMatricula()
                + ", nombre=" + getNombre()
                + ", capacidadContenedor=" + capacidadContenedor
                + '}';
    }
}
