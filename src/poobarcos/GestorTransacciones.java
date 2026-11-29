package poobarcos;

import java.util.ArrayList;
import java.util.List;

public class GestorTransacciones {

    private List<TransaccionMercantil> transacciones;

    public GestorTransacciones() {
        this.transacciones = new ArrayList<>();
    }

    public List<TransaccionMercantil> getTransacciones() {
        return transacciones;
    }

    public boolean registrar(TransaccionMercantil transaccion) {
        if (transaccion == null
                || transaccion.getClave() == null
                || !Validar.numeroPositivo(transaccion.getClave())
                || !Validar.numeroEntero(transaccion.getClave())
                || !Boolean.TRUE.equals(transaccion.validarCapacidad())) {
            return false;
        }
        if (consultarTransaccion(transaccion.getClave()) != null) {
            return false;
        }
        this.transacciones.add(transaccion);
        return true;
    }

    public TransaccionMercantil consultarTransaccion(Integer clave) {
        if (clave == null
                || !Validar.numeroPositivo(clave)
                || !Validar.numeroEntero(clave)) {
            return null;
        }
        for (TransaccionMercantil transaccion : this.transacciones) {
            if (clave.equals(transaccion.getClave())) {
                return transaccion;
            }
        }
        return null;
    }

    public boolean eliminarTransaccion(TransaccionMercantil transaccion) {
        if (transaccion == null || transaccion.getClave() == null) {
            return false;
        }
        for (int i = 0; i < this.transacciones.size(); i++) {
            if (transaccion.getClave().equals(this.transacciones.get(i).getClave())) {
                this.transacciones.remove(i);
                return true;
            }
        }
        return false;
    }
}
