
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private Controlador controlador;

    public void Principal() {
        this.controlador = new Controlador();
    }

    private void mostrarMenu() {
        System.out.println("\n--- Gimnasio - Menú ---");
        System.out.println("1. Registrar miembro");
        System.out.println("2. Registrar entrenador");
        System.out.println("3. Registrar rutina");
        System.out.println("4. Asignar rutina a miembro");
        System.out.println("5. Listar miembros");
        System.out.println("6. Listar entrenadores");
        System.out.println("7. Listar rutinas");
        System.out.println("8. Reporte: rutina más popular");
        System.out.println("9. Reporte: entrenador con más alumnos");
        System.out.println("10. Reporte: cantidad de rutinas activas");
        System.out.println("0. Salir");
        System.out.print("Ingrese opción: ");
    }

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            try {
                mostrarMenu();
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1:
                        System.out.print("ID miembro: ");
                        int idM = sc.nextInt(); sc.nextLine();
                        System.out.print("Nombre miembro: ");
                        String nomM = sc.nextLine();
                        if (controlador.registrarMiembro(idM, nomM)) {
                            System.out.println("Miembro registrado correctamente.");
                        } else {
                            System.out.println("Error: ya existe un miembro con ese ID.");
                        }
                        break;

                    case 2:
                        System.out.print("ID entrenador: ");
                        int idE = sc.nextInt(); sc.nextLine();
                        System.out.print("Nombre entrenador: ");
                        String nomE = sc.nextLine();
                        if (controlador.registrarEntrenador(idE, nomE)) {
                            System.out.println("Entrenador registrado correctamente.");
                        } else {
                            System.out.println("Error: ya existe un entrenador con ese ID.");
                        }
                        break;

                    case 3:
                        System.out.print("Nombre rutina: ");
                        String nomR = sc.nextLine();
                        System.out.print("Descripción: ");
                        String desc = sc.nextLine();
                        System.out.print("¿Activa? (s/n): ");
                        String a = sc.nextLine();
                        boolean activa = a.equalsIgnoreCase("s") || a.equalsIgnoreCase("y");
                        if (controlador.registrarRutina(nomR, desc, activa)) {
                            System.out.println("Rutina registrada correctamente.");
                        } else {
                            System.out.println("Error: ya existe una rutina con ese nombre.");
                        }
                        break;

                    case 4:
                        System.out.print("ID miembro: ");
                        int idMem = sc.nextInt(); sc.nextLine();
                        System.out.print("Nombre rutina a asignar: ");
                        String rutAsign = sc.nextLine();
                        System.out.print("ID entrenador asignado: ");
                        int idEntr = sc.nextInt(); sc.nextLine();
                        System.out.println(controlador.asignarRutinaMiembro(idMem, rutAsign, idEntr));
                        break;

                    case 5:
                        System.out.println("--- Miembros ---");
                        for (Miembro m : controlador.getGym().getMiembros()) {
                            System.out.println(m);
                        }
                        break;

                    case 6:
                        System.out.println("--- Entrenadores ---");
                        for (Entrenador ent : controlador.getGym().getEntrenadores()) {
                            System.out.println(ent);
                        }
                        break;

                    case 7:
                        System.out.println("--- Rutinas ---");
                        for (Rutina r : controlador.getGym().getRutinas()) {
                            System.out.println(r);
                        }
                        break;

                    case 8:
                        Rutina popular = controlador.obtenerRutinaMasPopular();
                        if (popular != null) {
                            System.out.println("Rutina más popular: " + popular.getNombre() + " con " +
                                    popular.getCantPracticantes() + " practicantes.");
                        } else {
                            System.out.println("No hay rutinas registradas.");
                        }
                        break;

                    case 9:
                        Entrenador top = controlador.obtenerEntrenadorConMasAlumnos();
                        if (top != null) {
                            System.out.println("Entrenador con más alumnos: " + top.getNombre() + " con " +
                                    top.getCantAlumnos() + " alumnos.");
                        } else {
                            System.out.println("No hay entrenadores registrados.");
                        }
                        break;

                    case 10:
                        System.out.println("Rutinas activas: " + controlador.obtenerRutinasActivas());
                        break;

                    case 0:
                        System.out.println("Saliendo. ¡Hasta luego!");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: ingrese un número válido.");
                sc.nextLine(); // limpiar entrada inválida
            }

        } while (opcion != 0);

        sc.close();
    }

    public static void main(String[] args) {
        Main app = new Main();
        System.out.println("Bienvenido al sistema del Gimnasio.");
        app.ejecutar();
    }
}
