package poobarcos.clases;

public class Validar {

    private Validar() {
    }

    public static boolean validarTexto(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }

    public static boolean numeroPositivo(double valor) {
        return !Double.isNaN(valor) && !Double.isInfinite(valor) && valor > 0;
    }

    public static boolean numeroEntero(double valor) {
        return !Double.isNaN(valor) && !Double.isInfinite(valor) && valor % 1 == 0;
    }
}
