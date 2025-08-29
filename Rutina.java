

import java.util.ArrayList;

public class Rutina {
    private String nombre;
    private String descripcion;
    private boolean activa;
    private ArrayList<Miembro> practicantes;

    public Rutina(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.activa = true;
        this.practicantes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    public ArrayList<Miembro> getPracticantes() {
        return practicantes;
    }

    public void agregarPracticante(Miembro miembro) {
        if (miembro != null && !practicantes.contains(miembro)) {
            practicantes.add(miembro);
        }
    }

    public int getCantPracticantes() {
        return practicantes.size();
    }

    public String toString() {
        return "Rutina: " + nombre + ", Descripcion: " + descripcion + ", Activa: " + activa + ", Cantidad de Practicantes: " + getCantPracticantes();
    }
} 

