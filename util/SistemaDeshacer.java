package util;

import Estructuras.Pila;
import Excepciones.PilaDeshacerVaciaException;
import Modelo.Aula;
import Modelo.Estudiante;
import Modelo.Materia;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.TreeMap;

public class SistemaDeshacer {
    private Pila<Operacion> pilaDeshacer = new Pila();
    private Pila<Operacion> pilaRehacer = new Pila();
    private HashMap<String, Estudiante> estudiantes;
    private HashMap<String, Materia> materias;
    private TreeMap<String, Aula> aulas;

    public SistemaDeshacer(HashMap<String, Estudiante> var1, HashMap<String, Materia> var2,
            TreeMap<String, Aula> var3) {
        this.estudiantes = var1;
        this.materias = var2;
        this.aulas = var3;
    }

    public void registrar(Operacion var1) {
        this.pilaDeshacer.apilar(var1);
        this.pilaRehacer.limpiar();
    }

    public void deshacer() {
        try {
            Operacion var1 = (Operacion) this.pilaDeshacer.desapilar();
            System.out.println("\nDeshaciendo: " + var1.getDescripcion());
            this.aplicarInverso(var1);
            this.pilaRehacer.apilar(var1);
        } catch (PilaDeshacerVaciaException var2) {
            System.out.println("Error: PilaDeshacerVaciaException - " + var2.getMessage());
        }

    }

    public void rehacer() {
        try {
            Operacion var1 = (Operacion) this.pilaRehacer.desapilar();
            System.out.println("\nRehaciendo: " + var1.getDescripcion());
            this.aplicarDirecto(var1);
            this.pilaDeshacer.apilar(var1);
        } catch (PilaDeshacerVaciaException var2) {
            System.out.println("Error: PilaDeshacerVaciaException - No hay operaciones para rehacer.");
        }

    }

    private void aplicarInverso(Operacion var1) {
        switch (var1.getTipo()) {
            case INSCRIBIR_ESTUDIANTE:
                Materia var2 = (Materia) this.materias.get(var1.getCodigoMateria());
                if (var2 != null) {
                    var2.cancelarInscripcion(var1.getIdEstudiante());
                }

                PrintStream var6 = System.out;
                String var7 = var1.getIdEstudiante();
                var6.println("  -> " + var7 + " ya NO esta inscrito en " + var1.getCodigoMateria());
                break;
            case CANCELAR_INSCRIPCION:
                Materia var3 = (Materia) this.materias.get(var1.getCodigoMateria());
                if (var3 != null) {
                    var3.inscribir(var1.getIdEstudiante());
                }

                PrintStream var10000 = System.out;
                String var10001 = var1.getIdEstudiante();
                var10000.println("  -> Inscripcion restaurada: " + var10001 + " en " + var1.getCodigoMateria());
                break;
            case ELIMINAR_ESTUDIANTE:
                Estudiante var4 = var1.getEstudianteEliminado();
                this.estudiantes.put(var4.getId(), var4);
                System.out.println("  -> Estudiante " + var4.getNombre() + " restaurado.");
                break;
            case CAMBIAR_HORARIO:
                Aula var5 = (Aula) this.aulas.get(var1.getNombreAula());
                if (var5 != null) {
                    var5.restaurarHorario(var1.getEstadoHorario());
                }

                System.out.println("  -> Horario del aula " + var1.getNombreAula() + " restaurado.");
                break;
            case REGISTRAR_NOTA:
                System.out.println("  -> Nota revertida. Registre la nota correcta manualmente.");
        }

    }

    private void aplicarDirecto(Operacion var1) {
        switch (var1.getTipo()) {
            case INSCRIBIR_ESTUDIANTE:
                Materia var2 = (Materia) this.materias.get(var1.getCodigoMateria());
                if (var2 != null) {
                    var2.inscribir(var1.getIdEstudiante());
                }

                PrintStream var10000 = System.out;
                String var10001 = var1.getIdEstudiante();
                var10000.println("  -> " + var10001 + " inscrito nuevamente en " + var1.getCodigoMateria());
                break;
            case ELIMINAR_ESTUDIANTE:
                this.estudiantes.remove(var1.getEstudianteEliminado().getId());
                System.out.println("  -> Estudiante eliminado nuevamente.");
                break;
            default:
                System.out.println("  -> Operacion reaplicada.");
        }

    }

    public boolean hayParaDeshacer() {
        return !this.pilaDeshacer.estaVacia();
    }

    public boolean hayParaRehacer() {
        return !this.pilaRehacer.estaVacia();
    }
}
