package poobarcos.pojos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import poobarcos.clases.Validar;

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
        if (atraco.getFechaHoraEntrada() != null
                && atraco.getFechaHoraSalida() != null
                && atraco.getFechaHoraSalida().isBefore(atraco.getFechaHoraEntrada())) {
            return;
        }
        if (this.atracos == null) {
            this.atracos = new ArrayList<>();
        }
        if (this.capacidadBarcos == null || contarAtracosSimultaneos(atraco) < this.capacidadBarcos) {
            this.atracos.add(atraco);
        }
    }

    public int contarAtracosSimultaneos(Atraco nuevo) {
        int simultaneos = 0;
        if (this.atracos == null || nuevo == null) {
            return 0;
        }
        for (Atraco existente : this.atracos) {
            if (seTraslapan(existente, nuevo)) {
                simultaneos++;
            }
        }
        return simultaneos;
    }

    private boolean seTraslapan(Atraco existente, Atraco nuevo) {
        if (existente == null || nuevo == null) {
            return false;
        }
        LocalDateTime e1 = existente.getFechaHoraEntrada();
        LocalDateTime s1 = existente.getFechaHoraSalida();
        LocalDateTime e2 = nuevo.getFechaHoraEntrada();
        LocalDateTime s2 = nuevo.getFechaHoraSalida();
        if (e1 == null || e2 == null) {
            return true;
        }
        boolean finDespuesInicio1 = s1 == null || e2.isBefore(s1);
        boolean finDespuesInicio2 = s2 == null || e1.isBefore(s2);
        return finDespuesInicio1 && finDespuesInicio2;
    }

    public List<Atraco> buscarAtracosPorBarco(Integer matricula) {
        List<Atraco> resultado = new ArrayList<>();
        if (matricula == null || this.atracos == null) {
            return resultado;
        }
        for (Atraco atraco : this.atracos) {
            if (atraco != null
                    && atraco.getBarco() != null
                    && matricula.equals(atraco.getBarco().getMatricula())) {
                resultado.add(atraco);
            }
        }
        return resultado;
    }

    public Atraco buscarUltimoAtracoPorBarco(Integer matricula) {
        List<Atraco> encontrados = buscarAtracosPorBarco(matricula);
        if (encontrados.isEmpty()) {
            return null;
        }
        return encontrados.get(encontrados.size() - 1);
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
