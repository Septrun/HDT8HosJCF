package com.template;

/**
 * Implementa Comparable para ser usada en colas de prioridad.
 */
public class Paciente implements Comparable<Paciente> {
    private String nombre;
    private String sintoma;
    private String prioridad;

    public Paciente(String nombre, String sintoma, String prioridad) {
        this.nombre = nombre.trim();
        this.sintoma = sintoma.trim();
        this.prioridad = prioridad.trim();
    }

    /**
     * @return El código de prioridad (A, B, C, D o E)
     */
    public String getPrioridad() {
        return prioridad;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public int compareTo(Paciente otro) {
        return this.prioridad.compareTo(otro.prioridad);
    }

    @Override
    public String toString() {
        return nombre + ", " + sintoma + ", " + prioridad;
    }
}