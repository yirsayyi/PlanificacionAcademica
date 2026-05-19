import util.SistemaUniversitario;
import Excepciones.*;
import java.util.Scanner;

public class Main {

    private static SistemaUniversitario sistema = new SistemaUniversitario();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // El menu aparece UNA SOLA VEZ al inicio
        mostrarMenu();
        int opcion = -1;
        while (opcion != 0) {
            opcion = leerInt("\nSeleccione una opcion: ");
            procesarOpcion(opcion);
        }
        System.out.println("Sistema cerrado. Hasta luego.");
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n");
        System.out.println("  PLANIFICACION ACADEMICA - SISTEMA UNIVERSITARIO");
        System.out.println("");
        System.out.println(" GESTION DE ESTUDIANTES ");
        System.out.println("  1.  Registrar estudiante");
        System.out.println("  2.  Buscar estudiante por ID");
        System.out.println("  3.  Listar todos los estudiantes");
        System.out.println("  4.  Eliminar estudiante");
        System.out.println(" GESTION DE MATERIAS ");
        System.out.println("  5.  Crear materia");
        System.out.println("  6.  Agregar prerequisito");
        System.out.println("  7.  Mostrar prerequisitos");
        System.out.println("  8.  Inscribir estudiante en materia");
        System.out.println("  9.  Cancelar inscripcion");
        System.out.println("  10. Mostrar cola de espera");
        System.out.println("  11. Listar materias");
        System.out.println(" GESTION DE HORARIOS ");
        System.out.println("  12. Reservar horario en aula");
        System.out.println("  13. Liberar horario");
        System.out.println("  14. Consultar disponibilidad");
        System.out.println("  15. Ver horario de aula");
        System.out.println(" RUTAS ENTRE EDIFICIOS ");
        System.out.println("  16. Agregar conexion entre edificios");
        System.out.println("  17. Calcular ruta mas corta");
        System.out.println(" REPORTES ACADEMICOS ");
        System.out.println("  18. Registrar nota");
        System.out.println("  19. Ver reporte academico");
        System.out.println("  20. Reporte anterior (atras)");
        System.out.println(" DESHACER / REHACER ");
        System.out.println("  21. Deshacer ultima operacion");
        System.out.println("  22. Rehacer ultima operacion");
        System.out.println(" OTROS ");
        System.out.println("  23. Listar facultades");
        System.out.println("  24. Listar aulas");
        System.out.println("  0.  Salir");
    }

    private static void procesarOpcion(int op) {
        switch (op) {
            case 1: {
                System.out.println("\n--- REGISTRO DE ESTUDIANTE ---");
                String id  = leerTexto("ID: ");
                String nom = leerTexto("Nombre: ");
                String em  = leerTexto("Email: ");
                int    sem = leerInt  ("Semestre actual: ");
                sistema.registrarEstudiante(nom, id, em, sem);
                break;
            }
            case 2: {
                System.out.println("\n--- BUSCAR ESTUDIANTE ---");
                String id = leerTexto("ID: ");
                sistema.mostrarEstudiante(id);
                break;
            }
            case 3:
                sistema.listarEstudiantes();
                break;
            case 4: {
                System.out.println("\n--- ELIMINAR ESTUDIANTE ---");
                String id = leerTexto("ID: ");
                sistema.eliminarEstudiante(id);
                break;
            }
            case 5: {
                System.out.println("\n--- CREAR MATERIA ---");
                String cod  = leerTexto("Codigo: ");
                String nom  = leerTexto("Nombre: ");
                int    cupos= leerInt  ("Cupos maximos: ");
                int    cred = leerInt  ("Creditos: ");
                sistema.crearMateria(cod, nom, cupos, cred);
                break;
            }
            case 6: {
                System.out.println("\n--- AGREGAR PREREQUISITO ---");
                String mat = leerTexto("Codigo materia: ");
                String pre = leerTexto("Codigo prerequisito: ");
                sistema.agregarPrerequisito(mat, pre);
                break;
            }
            case 7: {
                String cod = leerTexto("Codigo materia: ");
                sistema.mostrarPrerequisitos(cod);
                break;
            }
            case 8: {
                System.out.println("\n--- INSCRIBIR ESTUDIANTE ---");
                String id  = leerTexto("ID estudiante: ");
                String mat = leerTexto("Codigo materia: ");
                try {
                    sistema.inscribirEstudiante(id, mat);
                } catch (EstudianteNoEncontradoException ex) {
                    System.out.println("Error: EstudianteNoEncontradoException - " + ex.getMessage());
                } catch (PreRequisitoNoAprobadoException ex) {
                    System.out.println("Error: PreRequisitoNoAprobadoException - " + ex.getMessage());
                } catch (CupoLlenoException ex) {
                    System.out.println("Error: CupoLlenoException - " + ex.getMessage());
                }
                break;
            }
            case 9: {
                System.out.println("\n--- CANCELAR INSCRIPCION ---");
                String id  = leerTexto("ID estudiante: ");
                String mat = leerTexto("Codigo materia: ");
                sistema.cancelarInscripcion(id, mat);
                break;
            }
            case 10: {
                String cod = leerTexto("Codigo materia: ");
                sistema.mostrarColaEspera(cod);
                break;
            }
            case 11:
                sistema.listarMaterias();
                break;
            case 12: {
                System.out.println("\n--- RESERVAR HORARIO ---");
                sistema.listarAulas();
                String aula = leerTexto("Nombre aula: ");
                int    dia  = leerInt  ("Dia (0=Dom,1=Lun,2=Mar,3=Mie,4=Jue,5=Vie,6=Sab): ");
                int    hora = leerInt  ("Hora (0-23): ");
                int    dur  = leerInt  ("Duracion (horas): ");
                sistema.reservarHorario(aula, dia, hora, dur);
                break;
            }
            case 13: {
                System.out.println("\n--- LIBERAR HORARIO ---");
                String aula = leerTexto("Nombre aula: ");
                int    dia  = leerInt  ("Dia: ");
                int    hora = leerInt  ("Hora: ");
                int    dur  = leerInt  ("Duracion: ");
                sistema.liberarHorario(aula, dia, hora, dur);
                break;
            }
            case 14: {
                String aula = leerTexto("Nombre aula: ");
                int    dia  = leerInt  ("Dia: ");
                int    hora = leerInt  ("Hora: ");
                sistema.consultarDisponibilidad(aula, dia, hora);
                break;
            }
            case 15: {
                String aula = leerTexto("Nombre aula: ");
                sistema.mostrarHorarioAula(aula);
                break;
            }
            case 16: {
                sistema.mostrarEdificios();
                int a    = leerInt("Indice edificio A: ");
                int b    = leerInt("Indice edificio B: ");
                int dist = leerInt("Distancia (metros): ");
                sistema.agregarConexion(a, b, dist);
                break;
            }
            case 17: {
                sistema.mostrarEdificios();
                int origen  = leerInt("Indice origen: ");
                int destino = leerInt("Indice destino: ");
                sistema.calcularRuta(origen, destino);
                break;
            }
            case 18: {
                System.out.println("\n--- REGISTRAR NOTA ---");
                String id  = leerTexto("ID estudiante: ");
                int    sem = leerInt  ("Semestre (1-10): ");
                String cod = leerTexto("Codigo materia: ");
                double n   = leerDouble("Nota (0.0 - 5.0): ");
                sistema.registrarNota(id, sem, cod, n);
                break;
            }
            case 19: {
                String id = leerTexto("ID estudiante: ");
                sistema.verReporteAcademico(id);
                break;
            }
            case 20:
                sistema.reporteAnterior();
                break;
            case 21:
                sistema.deshacer();
                break;
            case 22:
                sistema.rehacer();
                break;
            case 23:
                sistema.mostrarFacultades();
                break;
            case 24:
                sistema.listarAulas();
                break;
            case 0:
                break;
            default:
                System.out.println("Opcion invalida.");
        }
    }

    private static String leerTexto(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int leerInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static double leerDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero decimal valido.");
            }
        }
    }
}