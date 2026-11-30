package poobarcos.clases;

import java.util.ArrayList;
import java.util.List;
import poobarcos.pojos.ZonaPesca;

public class GestorZonasPesca {

    private List<ZonaPesca> zonasPesca;

    public GestorZonasPesca() {
        this.zonasPesca = new ArrayList<>();
    }

    public List<ZonaPesca> getZonasPesca() {
        return zonasPesca;
    }

    public boolean registrar(ZonaPesca zona) {
        if (zona == null
                || zona.getClaveGeolocalizacion() == null
                || !Validar.numeroPositivo(zona.getClaveGeolocalizacion())
                || !Validar.numeroEntero(zona.getClaveGeolocalizacion())
                || !Validar.numeroPositivo(zona.getRadioKM())) {
            return false;
        }
        if (consultarZona(zona.getClaveGeolocalizacion()) != null) {
            return false;
        }
        this.zonasPesca.add(zona);
        return true;
    }

    public ZonaPesca consultarZona(Integer clave) {
        if (clave == null
                || !Validar.numeroPositivo(clave)
                || !Validar.numeroEntero(clave)) {
            return null;
        }
        for (ZonaPesca zona : this.zonasPesca) {
            if (clave.equals(zona.getClaveGeolocalizacion())) {
                return zona;
            }
        }
        return null;
    }

    public boolean modificarZona(ZonaPesca zona) {
        if (zona == null
                || zona.getClaveGeolocalizacion() == null
                || !Validar.numeroPositivo(zona.getClaveGeolocalizacion())
                || !Validar.numeroEntero(zona.getClaveGeolocalizacion())
                || !Validar.numeroPositivo(zona.getRadioKM())) {
            return false;
        }
        for (int i = 0; i < this.zonasPesca.size(); i++) {
            if (zona.getClaveGeolocalizacion().equals(this.zonasPesca.get(i).getClaveGeolocalizacion())) {
                this.zonasPesca.set(i, zona);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarZona(ZonaPesca zona) {
        if (zona == null || zona.getClaveGeolocalizacion() == null) {
            return false;
        }
        for (int i = 0; i < this.zonasPesca.size(); i++) {
            if (zona.getClaveGeolocalizacion().equals(this.zonasPesca.get(i).getClaveGeolocalizacion())) {
                this.zonasPesca.remove(i);
                return true;
            }
        }
        return false;
    }
}
