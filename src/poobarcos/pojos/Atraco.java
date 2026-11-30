package poobarcos.pojos;

import java.time.LocalDateTime;

public class Atraco {

    private Barco barco;
    private LocalDateTime fechaHoraEntrada;
    private LocalDateTime fechaHoraSalida;

    public Atraco() {
    }

    public Atraco(Barco barco, LocalDateTime fechaHoraEntrada, LocalDateTime fechaHoraSalida) {
        this.barco = barco;
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.fechaHoraSalida = fechaHoraSalida;
    }

    public Barco getBarco() {
        return barco;
    }

    public void setBarco(Barco barco) {
        this.barco = barco;
    }

    public LocalDateTime getFechaHoraEntrada() {
        return fechaHoraEntrada;
    }

    public void setFechaHoraEntrada(LocalDateTime fechaHoraEntrada) {
        this.fechaHoraEntrada = fechaHoraEntrada;
    }

    public LocalDateTime getFechaHoraSalida() {
        return fechaHoraSalida;
    }

    public void setFechaHoraSalida(LocalDateTime fechaHoraSalida) {
        this.fechaHoraSalida = fechaHoraSalida;
    }

    @Override
    public String toString() {
        return "Atraco{"
                + "barco=" + (barco != null ? barco.getNombre() : null)
                + ", fechaHoraEntrada=" + fechaHoraEntrada
                + ", fechaHoraSalida=" + fechaHoraSalida
                + '}';
    }
}
