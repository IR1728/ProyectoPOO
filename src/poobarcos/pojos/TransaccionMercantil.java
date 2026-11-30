package poobarcos.pojos;

import java.time.LocalDateTime;
import poobarcos.clases.Validar;

public class TransaccionMercantil {

    private Integer clave;
    private LocalDateTime fechaYHora;
    private Barco barco;
    private Puerto puerto;
    private Atraco atraco;
    private Boolean tipoTransaccion;
    private Double cantidad;

    public TransaccionMercantil() {
    }

    public TransaccionMercantil(Integer clave, LocalDateTime fechaYHora, Barco barco, Boolean tipoTransaccion,
            Double cantidad) {
        if (clave != null && Validar.numeroPositivo(clave) && Validar.numeroEntero(clave)) {
            this.clave = clave;
        }
        this.fechaYHora = fechaYHora;
        this.barco = barco;
        this.tipoTransaccion = tipoTransaccion;
        if (cantidad != null && Validar.numeroPositivo(cantidad)) {
            this.cantidad = cantidad;
        }
    }

    public TransaccionMercantil(Integer clave, LocalDateTime fechaYHora, Barco barco, Puerto puerto, Atraco atraco,
            Boolean tipoTransaccion, Double cantidad) {
        if (clave != null && Validar.numeroPositivo(clave) && Validar.numeroEntero(clave)) {
            this.clave = clave;
        }
        this.fechaYHora = fechaYHora;
        this.barco = barco;
        this.puerto = puerto;
        this.atraco = atraco;
        this.tipoTransaccion = tipoTransaccion;
        if (cantidad != null && Validar.numeroPositivo(cantidad)) {
            this.cantidad = cantidad;
        }
    }

    public Integer getClave() {
        return clave;
    }

    public void setClave(Integer clave) {
        if (clave != null && Validar.numeroPositivo(clave) && Validar.numeroEntero(clave)) {
            this.clave = clave;
        }
    }

    public LocalDateTime getFechaYHora() {
        return fechaYHora;
    }

    public void setFechaYHora(LocalDateTime fechaYHora) {
        this.fechaYHora = fechaYHora;
    }

    public Barco getBarco() {
        return barco;
    }

    public void setBarco(Barco barco) {
        this.barco = barco;
    }

    public Puerto getPuerto() {
        return puerto;
    }

    public void setPuerto(Puerto puerto) {
        this.puerto = puerto;
    }

    public Atraco getAtraco() {
        return atraco;
    }

    public void setAtraco(Atraco atraco) {
        this.atraco = atraco;
    }

    public Boolean getTipoTransaccion() {
        return tipoTransaccion;
    }

    public void setTipoTransaccion(Boolean tipoTransaccion) {
        this.tipoTransaccion = tipoTransaccion;
    }

    public Double getCantidad() {
        return cantidad;
    }

    public void setCantidad(Double cantidad) {
        if (cantidad != null && Validar.numeroPositivo(cantidad)) {
            this.cantidad = cantidad;
        }
    }

    public Boolean validarCapacidad() {
        if (this.barco == null || this.cantidad == null || !Validar.numeroPositivo(this.cantidad)) {
            return false;
        }
        return this.barco.validarCapacidadTransaccion(this.cantidad);
    }

    @Override
    public String toString() {
        return "TransaccionMercantil{"
                + "clave=" + clave
                + ", fechaYHora=" + fechaYHora
                + ", barco=" + (barco != null ? barco.getNombre() : null)
                + ", puerto=" + (puerto != null ? puerto.getNombre() : null)
                + ", tipoTransaccion=" + tipoTransaccion
                + ", cantidad=" + cantidad
                + '}';
    }
}
