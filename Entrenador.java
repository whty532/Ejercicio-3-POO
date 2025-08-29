

import java.util.ArrayList;

public class Entrenador {
    private int id;
    private String nombre;
    private ArrayList<Miembro> alumnos;

    public Entrenador(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.alumnos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Miembro> getAlumnos() {
        return alumnos;
    }

    public void agregarAlumno(Miembro miembro) {
        if (miembro != null && !alumnos.contains(miembro)) {
            alumnos.add(miembro);
        }
    }

    public int getCantAlumnos() {
        return alumnos.size();
    }

    public String toString() {
        return "Entrenador: " + nombre + ", ID: " + id + ", Cantidad de Alumnos: " + getCantAlumnos();
    }
}
