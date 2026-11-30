package poobarcos.pojos;

import java.util.Date;
import poobarcos.clases.Validar;

public class Barco {

    private Integer matricula;
    private String bandera;
    private String nombre;
    private Integer pesoTon;
    private Date fechaBotadura;

    public Barco() {
    }

    public Barco(Integer matricula, String bandera, String nombre, Integer pesoTon, Date fechaBotadura) {
        if (matricula != null && Validar.numeroPositivo(matricula) && Validar.numeroEntero(matricula)) {
            this.matricula = matricula;
        }
        if (Validar.validarTexto(bandera)) {
            this.bandera = bandera;
        }
        if (Validar.validarTexto(nombre)) {
            this.nombre = nombre;
        }
        if (pesoTon != null && Validar.numeroPositivo(pesoTon) && Validar.numeroEntero(pesoTon)) {
            this.pesoTon = pesoTon;
        }
        this.fechaBotadura = fechaBotadura;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setMatricula(Integer matricula) {
        if (matricula != null && Validar.numeroPositivo(matricula) && Validar.numeroEntero(matricula)) {
            this.matricula = matricula;
        }
    }

    public String getBandera() {
        return bandera;
    }

    public void setBandera(String bandera) {
        if (Validar.validarTexto(bandera)) {
            this.bandera = bandera;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (Validar.validarTexto(nombre)) {
            this.nombre = nombre;
        }
    }

    public Integer getPesoTon() {
        return pesoTon;
    }

    public void setPesoTon(Integer pesoTon) {
        if (pesoTon != null && Validar.numeroPositivo(pesoTon) && Validar.numeroEntero(pesoTon)) {
            this.pesoTon = pesoTon;
        }
    }

    public Date getFechaBotadura() {
        return fechaBotadura;
    }

    public void setFechaBotadura(Date fechaBotadura) {
        this.fechaBotadura = fechaBotadura;
    }

    public boolean validarCapacidadTransaccion(Double cantidad) {
        return cantidad != null
                && Validar.numeroPositivo(cantidad)
                && this.pesoTon != null
                && cantidad <= this.pesoTon;
    }

    @Override
    public String toString() {
        return "Barco{"
                + "matricula=" + matricula
                + ", bandera=" + bandera
                + ", nombre=" + nombre
                + ", pesoTon=" + pesoTon
                + ", fechaBotadura=" + fechaBotadura
                + '}';
    }
}
