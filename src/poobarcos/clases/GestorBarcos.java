package poobarcos.clases;

import java.util.ArrayList;
import java.util.List;
import poobarcos.pojos.Barco;

public class GestorBarcos {

    private List<Barco> barcos;

    public GestorBarcos() {
        this.barcos = new ArrayList<>();
    }

    public List<Barco> getBarcos() {
        return barcos;
    }

    public boolean registrar(Barco barco) {
        if (barco == null
                || barco.getMatricula() == null
                || !Validar.numeroPositivo(barco.getMatricula())
                || !Validar.numeroEntero(barco.getMatricula())
                || !Validar.validarTexto(barco.getNombre())
                || !Validar.validarTexto(barco.getBandera())) {
            return false;
        }
        if (consultarBarco(barco.getMatricula()) != null) {
            return false;
        }
        this.barcos.add(barco);
        return true;
    }

    public Barco consultarBarco(Integer matricula) {
        if (matricula == null
                || !Validar.numeroPositivo(matricula)
                || !Validar.numeroEntero(matricula)) {
            return null;
        }
        for (Barco barco : this.barcos) {
            if (matricula.equals(barco.getMatricula())) {
                return barco;
            }
        }
        return null;
    }

    public boolean modificarBarco(Barco barco) {
        if (barco == null
                || barco.getMatricula() == null
                || !Validar.numeroPositivo(barco.getMatricula())
                || !Validar.numeroEntero(barco.getMatricula())
                || !Validar.validarTexto(barco.getNombre())
                || !Validar.validarTexto(barco.getBandera())) {
            return false;
        }
        for (int i = 0; i < this.barcos.size(); i++) {
            if (barco.getMatricula().equals(this.barcos.get(i).getMatricula())) {
                this.barcos.set(i, barco);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarBarco(Barco barco) {
        if (barco == null || barco.getMatricula() == null) {
            return false;
        }
        for (int i = 0; i < this.barcos.size(); i++) {
            if (barco.getMatricula().equals(this.barcos.get(i).getMatricula())) {
                this.barcos.remove(i);
                return true;
            }
        }
        return false;
    }
}
