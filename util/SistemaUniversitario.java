package util;

import Estructuras.ListaEnlazada;
import Excepciones.*;
import Modelo.*;

import java.util.HashMap;
import java.util.TreeMap;

public class SistemaUniversitario {

    private HashMap<String, Estudiante> estudiantes;
    private Estudiante[] arregloEstudiantes;   // Arreglo fijo de maximo 3 estudiantes
    private int contadorEstudiantes;           // Cuantos estudiantes hay registrados
    private static final int MAX_ESTUDIANTES = 3;
    private TreeMap<String, Aula>       aulas;
    private HashMap<String, Materia>    materias;
    private Facultad[]                  facultades;
    private GrafosEdificios             grafo;
    private SistemaDeshacer             sistemaDeshacer;
    private NavegadorReportes           navegadorReportes;

    private static final int MAX_FACULTADES = 5;

    public SistemaUniversitario() {
        estudiantes           = new HashMap<>();
        arregloEstudiantes    = new Estudiante[MAX_ESTUDIANTES];
        contadorEstudiantes   = 0;
        aulas             = new TreeMap<>();
        materias          = new HashMap<>();
        facultades        = new Facultad[MAX_FACULTADES];
        sistemaDeshacer   = new SistemaDeshacer(estudiantes, materias, aulas);
        navegadorReportes = new NavegadorReportes();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        // 5 facultades (arreglo fijo)
        facultades[0] = new Facultad("Ingenieria de Sistemas", "ISIST");
        facultades[1] = new Facultad("Ingenieria Civil",        "ICIV");
        facultades[2] = new Facultad("Administracion",          "ADMON");
        facultades[3] = new Facultad("Medicina",                "MED");
        facultades[4] = new Facultad("Derecho",                 "DER");

        // Aulas
        aulas.put("A101", new Aula("A101", 40));
        aulas.put("A102", new Aula("A102", 35));
        aulas.put("LAB1", new Aula("LAB1", 20));

        // Materias
        Materia prog1 = new Materia("PROG1", "Programacion I",       3, 3);
        Materia prog2 = new Materia("PROG2", "Programacion II",      3, 3);
        Materia edat  = new Materia("EDAT1", "Estructuras de Datos", 3, 3);
        Materia calc1 = new Materia("CALC1", "Calculo I",            3, 4);
        prog2.agregarPrerequisito("PROG1");
        edat.agregarPrerequisito("PROG2");
        materias.put("PROG1", prog1);
        materias.put("PROG2", prog2);
        materias.put("EDAT1", edat);
        materias.put("CALC1", calc1);

        // Grafo campus
        grafo = new GrafosEdificios();
        grafo.setEdificio(0, "Ingenieria");
        grafo.setEdificio(1, "Biblioteca");
        grafo.setEdificio(2, "Cafeteria");
        grafo.setEdificio(3, "Rectoria");
        grafo.setEdificio(4, "Laboratorios");
        grafo.agregarConexion(0, 1, 200);
        grafo.agregarConexion(0, 2, 150);
        grafo.agregarConexion(1, 3, 300);
        grafo.agregarConexion(2, 3, 180);
        grafo.agregarConexion(2, 4, 100);
        grafo.agregarConexion(0, 4, 120);
    }

    // ── ESTUDIANTES ───────────────────────────────────────────────────────

    public void registrarEstudiante(String nombre, String id, String email, int semestre) {
        if (estudiantes.containsKey(id)) {
            System.out.println("Ya existe un estudiante con ID: " + id); return;
        }
        if (contadorEstudiantes >= MAX_ESTUDIANTES) {
            System.out.println("No se pueden registrar mas de " + MAX_ESTUDIANTES + " estudiantes.");
            return;
        }
        Estudiante nuevo = new Estudiante(nombre, id, email, semestre);
        // Guardar en el arreglo nativo
        arregloEstudiantes[contadorEstudiantes] = nuevo;
        contadorEstudiantes++;
        // Guardar en el HashMap para busqueda rapida por ID
        estudiantes.put(id, nuevo);
        System.out.println("Estudiante registrado exitosamente.");
    }

    public void mostrarEstudiante(String id) {
        try {
            Estudiante e = buscarEstudiante(id);
            System.out.println("\nResultado encontrado:");
            e.mostrarInformacion();
        } catch (EstudianteNoEncontradoException ex) {
            System.out.println("Error: EstudianteNoEncontradoException - " + ex.getMessage());
        }
    }

    public Estudiante buscarEstudiante(String id) throws EstudianteNoEncontradoException {
        Estudiante e = estudiantes.get(id);
        if (e == null) throw new EstudianteNoEncontradoException("No existe estudiante con ID: " + id);
        return e;
    }

    public void listarEstudiantes() {
        if (contadorEstudiantes == 0) {
            System.out.println("No hay estudiantes registrados."); return;
        }
        System.out.println("\n--- Lista de Estudiantes (" + contadorEstudiantes + "/" + MAX_ESTUDIANTES + ") ---");
        // Recorrer el arreglo nativo
        for (int i = 0; i < contadorEstudiantes; i++) {
            arregloEstudiantes[i].mostrarInformacion();
            System.out.println();
        }
    }

    public void eliminarEstudiante(String id) {
        try {
            Estudiante e = buscarEstudiante(id);
            Operacion op = new Operacion(Operacion.Tipo.ELIMINAR_ESTUDIANTE,
                "Eliminar estudiante: " + e.getNombre());
            op.setEstudianteEliminado(e);
            sistemaDeshacer.registrar(op);
            estudiantes.remove(id);
            System.out.println("Estudiante eliminado. (Puede deshacerse con opcion 21)");
        } catch (EstudianteNoEncontradoException ex) {
            System.out.println("Error: EstudianteNoEncontradoException - " + ex.getMessage());
        }
    }

    // ── MATERIAS ──────────────────────────────────────────────────────────

    public void crearMateria(String codigo, String nombre, int cupos, int creditos) {
        if (materias.containsKey(codigo)) { System.out.println("Ya existe la materia: " + codigo); return; }
        materias.put(codigo, new Materia(codigo, nombre, cupos, creditos));
        System.out.println("Materia creada: " + nombre);
    }

    public void agregarPrerequisito(String codigoMateria, String codigoPrereq) {
        Materia m = materias.get(codigoMateria);
        if (m == null) { System.out.println("Materia no encontrada: " + codigoMateria); return; }
        m.agregarPrerequisito(codigoPrereq);
        System.out.println("Prerequisito " + codigoPrereq + " agregado a " + codigoMateria);
    }

    public void mostrarPrerequisitos(String codigoMateria) {
        Materia m = materias.get(codigoMateria);
        if (m == null) { System.out.println("Materia no encontrada."); return; }
        System.out.println("Prerequisitos de " + m.getNombre() + ": " + m.getPrerequisitos());
    }

    public void inscribirEstudiante(String idEstudiante, String codigoMateria)
            throws EstudianteNoEncontradoException, PreRequisitoNoAprobadoException, CupoLlenoException {
        Estudiante est = buscarEstudiante(idEstudiante);
        Materia mat = materias.get(codigoMateria);
        if (mat == null) throw new EstudianteNoEncontradoException("Materia no encontrada: " + codigoMateria);

        // Validar prerequisitos
        ListaEnlazada<String> prereqs = mat.getPrerequisitos();
        for (int i = 0; i < prereqs.getTamanio(); i++) {
            String pr = prereqs.obtener(i);
            if (!est.aproboMateria(pr))
                throw new PreRequisitoNoAprobadoException(
                    est.getNombre() + " no ha aprobado el prerequisito: " + pr);
        }

        if (!mat.tieneCupo()) {
            mat.agregarColaEspera(idEstudiante);
            throw new CupoLlenoException("Materia llena. " + est.getNombre() + " agregado a COLA DE ESPERA.");
        }

        mat.inscribir(idEstudiante);
        est.agregarHistorial(codigoMateria);

        Operacion op = new Operacion(Operacion.Tipo.INSCRIBIR_ESTUDIANTE,
            "Inscribir " + est.getNombre() + " en " + codigoMateria);
        op.setIdEstudiante(idEstudiante);
        op.setCodigoMateria(codigoMateria);
        sistemaDeshacer.registrar(op);

        System.out.println("Cupo disponible (cupos restantes: " + mat.getCuposRestantes() + ")");
    }

    public void cancelarInscripcion(String idEstudiante, String codigoMateria) {
        try {
            Estudiante est = buscarEstudiante(idEstudiante);
            Materia mat = materias.get(codigoMateria);
            if (mat == null) { System.out.println("Materia no encontrada."); return; }

            Operacion op = new Operacion(Operacion.Tipo.CANCELAR_INSCRIPCION,
                "Cancelar inscripcion de " + est.getNombre() + " en " + codigoMateria);
            op.setIdEstudiante(idEstudiante);
            op.setCodigoMateria(codigoMateria);
            sistemaDeshacer.registrar(op);

            String siguiente = mat.cancelarInscripcion(idEstudiante);
            System.out.println("Cancelacion exitosa. Cupo liberado.");
            if (siguiente != null)
                System.out.println("Asignando cupo a " + siguiente + " (primer estudiante en cola)");
        } catch (EstudianteNoEncontradoException ex) {
            System.out.println("Error: EstudianteNoEncontradoException - " + ex.getMessage());
        }
    }

    public void mostrarColaEspera(String codigoMateria) {
        Materia mat = materias.get(codigoMateria);
        if (mat == null) { System.out.println("Materia no encontrada."); return; }
        System.out.println("\n--- COLA DE ESPERA: " + mat.getNombre() + " ---");
        if (mat.getColaEspera().isEmpty()) { System.out.println("Sin estudiantes en espera."); return; }
        int pos = 1;
        for (String id : mat.getColaEspera()) System.out.println("Posicion " + pos++ + ": " + id);
        System.out.println("Total en espera: " + mat.getColaEspera().size());
    }

    public void listarMaterias() {
        System.out.println("\n--- Materias disponibles ---");
        for (Materia m : materias.values()) {
            System.out.println("  " + m);
            if (!m.getPrerequisitos().estaVacia())
                System.out.println("    Prerequisitos: " + m.getPrerequisitos());
        }
    }

    // ── HORARIOS ──────────────────────────────────────────────────────────

    public void reservarHorario(String nombreAula, int dia, int hora, int duracion) {
        Aula aula = aulas.get(nombreAula);
        if (aula == null) { System.out.println("Aula no encontrada: " + nombreAula); return; }
        try {
            Operacion op = new Operacion(Operacion.Tipo.CAMBIAR_HORARIO,
                "Reservar " + nombreAula + " dia:" + dia + " hora:" + hora);
            op.setEstadoHorario(aula.copiarHorario());
            op.setNombreAula(nombreAula);
            aula.reservar(dia, hora, duracion);
            sistemaDeshacer.registrar(op);
        } catch (HorarioConflictivoException ex) {
            System.out.println("Error: HorarioConflictivoException - " + ex.getMessage());
        }
    }

    public void liberarHorario(String nombreAula, int dia, int hora, int duracion) {
        Aula aula = aulas.get(nombreAula);
        if (aula == null) { System.out.println("Aula no encontrada."); return; }
        Operacion op = new Operacion(Operacion.Tipo.CAMBIAR_HORARIO,
            "Liberar " + nombreAula + " dia:" + dia + " hora:" + hora);
        op.setEstadoHorario(aula.copiarHorario());
        op.setNombreAula(nombreAula);
        aula.liberar(dia, hora, duracion);
        sistemaDeshacer.registrar(op);
    }

    public void consultarDisponibilidad(String nombreAula, int dia, int hora) {
        Aula aula = aulas.get(nombreAula);
        if (aula == null) { System.out.println("Aula no encontrada."); return; }
        boolean libre = aula.consultarDisponibilidad(dia, hora);
        System.out.println("Aula " + nombreAula + " - Dia " + dia + " Hora " + hora +
            ":00 -> " + (libre ? "LIBRE" : "OCUPADO"));
    }

    public void mostrarHorarioAula(String nombreAula) {
        Aula aula = aulas.get(nombreAula);
        if (aula == null) { System.out.println("Aula no encontrada."); return; }
        aula.mostrarHorario();
    }

    public void listarAulas() {
        System.out.println("\n--- Aulas (orden alfabetico) ---");
        for (Aula a : aulas.values()) System.out.println("  " + a);
    }

    // ── NOTAS Y REPORTES ──────────────────────────────────────────────────

    public void registrarNota(String idEstudiante, int semestre, String codMateria, double nota) {
        try {
            Estudiante e = buscarEstudiante(idEstudiante);
            Operacion op = new Operacion(Operacion.Tipo.REGISTRAR_NOTA,
                "Registrar nota " + codMateria + " sem:" + semestre + " nota:" + nota);
            op.setIdEstudiante(idEstudiante);
            op.setCodigoMateria(codMateria);
            op.setSemestreIdx(semestre - 1);
            sistemaDeshacer.registrar(op);
            e.registrarNota(semestre - 1, codMateria, nota);
            System.out.printf("Nota %.1f registrada para %s en %s (Semestre %d)%n",
                nota, e.getNombre(), codMateria, semestre);
        } catch (EstudianteNoEncontradoException ex) {
            System.out.println("Error: EstudianteNoEncontradoException - " + ex.getMessage());
        }
    }

    public void verReporteAcademico(String idEstudiante) {
        try {
            Estudiante e = buscarEstudiante(idEstudiante);
            String reporte = e.generarReporte();
            System.out.println(reporte);
            navegadorReportes.agregarReporte(reporte);
        } catch (EstudianteNoEncontradoException ex) {
            System.out.println("Error: EstudianteNoEncontradoException - " + ex.getMessage());
        }
    }

    public void reporteAnterior() { navegadorReportes.reporteAnterior(); }

    // ── RUTAS ─────────────────────────────────────────────────────────────

    public void mostrarEdificios()                    { grafo.mostrarEdificios(); }
    public void calcularRuta(int origen, int destino) { grafo.dijkstra(origen); }
    public void agregarConexion(int a, int b, int m)  { grafo.agregarConexion(a, b, m); }

    // ── DESHACER / REHACER ────────────────────────────────────────────────

    public void deshacer() { sistemaDeshacer.deshacer(); }
    public void rehacer()  { sistemaDeshacer.rehacer(); }

    // ── FACULTADES ────────────────────────────────────────────────────────

    public void mostrarFacultades() {
        System.out.println("\n--- Facultades ---");
        for (int i = 0; i < MAX_FACULTADES; i++) System.out.println("  " + i + ". " + facultades[i]);
    }

    public HashMap<String, Materia> getMaterias() { return materias; }
}