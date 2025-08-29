public class Controlador {
    private Gym gym;

    public Controlador() {
        this.gym = new Gym();
    }

    public Gym getGym() {
        return gym;
    }

    public boolean registrarMiembro(int id, String nombre) {
        if (gym.buscarMiembroId(id) == null) {
            Miembro miembro = new Miembro(nombre, id);
            gym.agregarMiembro(miembro);
            return true;
        }
        return false;
    }

    public String asignarRutinaMiembro(int idMiembro, String nombreRutina, int idEntrenador) {
        Miembro miembro = gym.buscarMiembroId(idMiembro);
        if (miembro == null) {
            return "Miembro no encontrado.";
        }
        Rutina rutina = gym.buscarRutinaNombre(nombreRutina);
        if (rutina == null) {
            return "Rutina no encontrada.";
        }
        Entrenador entrenador = gym.buscarEntrenadorId(idEntrenador);
        if (entrenador == null) {
            return "Entrenador no encontrado.";
        }

        miembro.setRutinaAsignada(rutina);
        miembro.setEntrenador(entrenador);

        rutina.agregarPracticante(miembro);
        entrenador.agregarAlumno(miembro);

        return "Rutina y entrenador asignados correctamente.";
    }

    public Rutina obtenerRutinaMasPopular() {
        return gym.getRutinaPopular();
    }

    public Entrenador obtenerEntrenadorConMasAlumnos() {
        return gym.getEntrenadorPopular();
    }

    public int obtenerRutinasActivas() {
        return gym.contarRutinasActivas();
    }

    public boolean registrarEntrenador(int id, String nombre) {
        throw new UnsupportedOperationException("Unimplemented method 'registrarEntrenador'");
    }

    public boolean registrarRutina(String nomR, String desc, boolean activa) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'registrarRutina'");
    }
}
