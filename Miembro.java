/**
 * Miembro.java
 * Universidad del Valle de Guatemala - CC2008
 * Autor: Gabriel Zambrano - 25676
 * Descripción: Modelo para representar a un miembro del gimnasio.
 * Fecha; 2025-08-29
 */

public class Miembro {
    private String nombre;
    private int id;
    private Rutina rutinaAsignada;
    private Entrenador entrenador;

    public Miembro(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
        this.rutinaAsignada = null;
        this.entrenador = null;
    }

    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    public Rutina getRutinaAsignada() {
        return rutinaAsignada;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public String toString() {
        String rut;
        if (rutinaAsignada != null) {
            rut = rutinaAsignada.getNombre();
        }
        else {
            rut = "Ninguna";
        }
        String ent;
        if (entrenador != null) {
            ent = entrenador.getNombre();
        }
        else {
            ent = "Ninguno";
        }

        return "Miembro: " + nombre + ", ID: " + id + ", Rutina Asignada: " + rut + ", Entrenador: " + ent;
    }

    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (o.getClass() != this.getClass()) {
            return false;
        }
        Miembro miembro = (Miembro) o;
        return this.id == miembro.id;
    }

    public int hashCode() {
        return id;
    }

    public void setRutinaAsignada(Rutina rutina) {
        throw new UnsupportedOperationException("Unimplemented method 'setRutinaAsignada'");
    }
}
