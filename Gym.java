
import java.util.ArrayList;

public class Gym {
    private ArrayList<Miembro> miembros;
    private ArrayList<Entrenador> entrenadores;
    private ArrayList<Rutina> rutinas;

    public Gym() {
        this.miembros = new ArrayList<>();
        this.entrenadores = new ArrayList<>();
        this.rutinas = new ArrayList<>();
    }

    public void agregarMiembro(Miembro miembro) {
        if (miembro != null && !miembros.contains(miembro)) {
            miembros.add(miembro);
        }
    }

    public void agregarEntrenador(Entrenador entrenador) {
        if (entrenador != null && !entrenadores.contains(entrenador)) {
            entrenadores.add(entrenador);
        }
    }

    public void agregarRutina(Rutina rutina) {
        if (rutina != null && !rutinas.contains(rutina)) {
            rutinas.add(rutina);
        }
    }

    public ArrayList<Miembro> getMiembros() {
        return miembros;
    }

    public ArrayList<Entrenador> getEntrenadores() {
        return entrenadores;
    }

    public ArrayList<Rutina> getRutinas() {
        return rutinas;
    }

    public Miembro buscarMiembroId(int id) {
        for (Miembro miembro : miembros) {
            if (miembro.getId() == id) {
                return miembro;
            }
        }
        return null;
    }

    public Entrenador buscarEntrenadorId(int id) {
        for (Entrenador entrenador : entrenadores) {
            if (entrenador.getId() == id) {
                return entrenador;
            }
        }
        return null;  
    }

    public Rutina buscarRutinaNombre(String nombre) {
        for (Rutina rutina : rutinas) {
            if (rutina.getNombre().equalsIgnoreCase(nombre)) {
                return rutina;
            }
        }
        return null;
    }
    
    public Rutina getRutinaPopular() {
        Rutina maspopular = null;
        int max = -1;
        for (Rutina rutina : rutinas) {
            int cant = rutina.getCantPracticantes();
            if (cant > max) {
                max = cant;
                maspopular = rutina;
            }
        }
        return maspopular;
    }

    public Entrenador getEntrenadorPopular() {
        Entrenador top = null;
        int max = -1;
        for (Entrenador entrenador : entrenadores) {
            int cant = entrenador.getCantAlumnos();
            if (cant > max) {
                max = cant;
                top = entrenador;
            }
        }
        return top;
    }

    public int contarRutinasActivas() {
        int contar = 0;
        for (Rutina rutina : rutinas) {
            if (rutina.isActiva()) {
                contar++;
            }
        }
        return contar;
    }
}
