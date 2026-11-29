package poobarcos;

import java.time.LocalDateTime;

public class TransaccionMercantil {

    private Integer clave;
    private LocalDateTime fechaYHora;
    private Barco barco;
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
        if (this.barco instanceof BarcoPesquero) {
            BarcoPesquero bp = (BarcoPesquero) this.barco;
            return bp.getCapacidadCargaTon() != null && this.cantidad <= bp.getCapacidadCargaTon();
        }
        if (this.barco instanceof BarcoCarga) {
            BarcoCarga bc = (BarcoCarga) this.barco;
            return bc.getCapacidadContenedor() != null
                    && Validar.numeroEntero(this.cantidad)
                    && this.cantidad <= bc.getCapacidadContenedor();
        }
        if (this.barco instanceof BarcoPasajeros) {
            BarcoPasajeros bpas = (BarcoPasajeros) this.barco;
            return bpas.getCapacidadPasajeros() != null
                    && Validar.numeroEntero(this.cantidad)
                    && this.cantidad <= bpas.getCapacidadPasajeros();
        }
        return this.barco.getPesoTon() != null && this.cantidad <= this.barco.getPesoTon();
    }

    @Override
    public String toString() {
        return "TransaccionMercantil{"
                + "clave=" + clave
                + ", fechaYHora=" + fechaYHora
                + ", barco=" + (barco != null ? barco.getNombre() : null)
                + ", tipoTransaccion=" + tipoTransaccion
                + ", cantidad=" + cantidad
                + '}';
    }
}
