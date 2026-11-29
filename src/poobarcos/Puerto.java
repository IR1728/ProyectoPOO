package poobarcos;

import java.util.ArrayList;
import java.util.List;

public class Puerto {

    private Integer codigo;
    private String nombre;
    private Integer capacidadBarcos;
    private String ciudad;
    private String pais;
    private List<Atraco> atracos;

    public Puerto() {
        this.atracos = new ArrayList<>();
    }

    public Puerto(Integer codigo, String nombre, Integer capacidadBarcos, String ciudad, String pais) {
        if (codigo != null && Validar.numeroPositivo(codigo) && Validar.numeroEntero(codigo)) {
            this.codigo = codigo;
        }
        if (Validar.validarTexto(nombre)) {
            this.nombre = nombre;
        }
        if (capacidadBarcos != null
                && Validar.numeroPositivo(capacidadBarcos)
                && Validar.numeroEntero(capacidadBarcos)) {
            this.capacidadBarcos = capacidadBarcos;
        }
        if (Validar.validarTexto(ciudad)) {
            this.ciudad = ciudad;
        }
        if (Validar.validarTexto(pais)) {
            this.pais = pais;
        }
        this.atracos = new ArrayList<>();
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        if (codigo != null && Validar.numeroPositivo(codigo) && Validar.numeroEntero(codigo)) {
            this.codigo = codigo;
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

    public Integer getCapacidadBarcos() {
        return capacidadBarcos;
    }

    public void setCapacidadBarcos(Integer capacidadBarcos) {
        if (capacidadBarcos != null
                && Validar.numeroPositivo(capacidadBarcos)
                && Validar.numeroEntero(capacidadBarcos)) {
            this.capacidadBarcos = capacidadBarcos;
        }
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if (Validar.validarTexto(ciudad)) {
            this.ciudad = ciudad;
        }
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        if (Validar.validarTexto(pais)) {
            this.pais = pais;
        }
    }

    public List<Atraco> getAtracos() {
        return atracos;
    }

    public void setAtracos(List<Atraco> atracos) {
        this.atracos = atracos != null ? atracos : new ArrayList<>();
    }

    public void registrarAtraco(Atraco atraco) {
        if (atraco == null) {
            return;
        }
        if (this.atracos == null) {
            this.atracos = new ArrayList<>();
        }
        if (this.capacidadBarcos == null || this.atracos.size() < this.capacidadBarcos) {
            this.atracos.add(atraco);
        }
    }

    @Override
    public String toString() {
        return "Puerto{"
                + "codigo=" + codigo
                + ", nombre=" + nombre
                + ", capacidadBarcos=" + capacidadBarcos
                + ", ciudad=" + ciudad
                + ", pais=" + pais
                + ", atracos=" + (atracos != null ? atracos.size() : 0)
                + '}';
    }
}
