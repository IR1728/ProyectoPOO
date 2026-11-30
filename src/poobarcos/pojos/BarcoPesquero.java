package poobarcos.pojos;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import poobarcos.clases.Validar;

public class BarcoPesquero extends Barco {

    private Double capacidadCargaTon;
    private List<ZonaPesca> zonasPesca;
    private List<EspeciePez> especies;

    public BarcoPesquero() {
        super();
        this.zonasPesca = new ArrayList<>();
        this.especies = new ArrayList<>();
    }

    public BarcoPesquero(Integer matricula, String bandera, String nombre, Integer pesoTon, Date fechaBotadura,
            Double capacidadCargaTon) {
        super(matricula, bandera, nombre, pesoTon, fechaBotadura);
        if (capacidadCargaTon != null && Validar.numeroPositivo(capacidadCargaTon)) {
            this.capacidadCargaTon = capacidadCargaTon;
        }
        this.zonasPesca = new ArrayList<>();
        this.especies = new ArrayList<>();
    }

    public Double getCapacidadCargaTon() {
        return capacidadCargaTon;
    }

    public void setCapacidadCargaTon(Double capacidadCargaTon) {
        if (capacidadCargaTon != null && Validar.numeroPositivo(capacidadCargaTon)) {
            this.capacidadCargaTon = capacidadCargaTon;
        }
    }

    public List<ZonaPesca> getZonasPesca() {
        return zonasPesca;
    }

    public void setZonasPesca(List<ZonaPesca> zonasPesca) {
        this.zonasPesca = zonasPesca != null ? zonasPesca : new ArrayList<>();
    }

    public List<EspeciePez> getEspecies() {
        return especies;
    }

    public void setEspecies(List<EspeciePez> especies) {
        this.especies = especies != null ? especies : new ArrayList<>();
    }

    public void agregarZonaPesca(ZonaPesca zonaPesca) {
        if (zonaPesca == null) {
            return;
        }
        if (this.zonasPesca == null) {
            this.zonasPesca = new ArrayList<>();
        }
        if (!this.zonasPesca.contains(zonaPesca)) {
            this.zonasPesca.add(zonaPesca);
        }
    }

    @Override
    public boolean validarCapacidadTransaccion(Double cantidad) {
        return cantidad != null
                && Validar.numeroPositivo(cantidad)
                && this.capacidadCargaTon != null
                && cantidad <= this.capacidadCargaTon;
    }

    @Override
    public String toString() {
        return "BarcoPesquero{"
                + "matricula=" + getMatricula()
                + ", nombre=" + getNombre()
                + ", capacidadCargaTon=" + capacidadCargaTon
                + ", zonasPesca=" + zonasPesca.size()
                + ", especies=" + especies.size()
                + '}';
    }
}
