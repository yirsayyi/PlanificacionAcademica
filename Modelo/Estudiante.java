package Modelo;

import Estructuras.ListaEnlazada;

public class Estudiante extends Persona {
    private int semestre;
    private Double[][] notas;
    private String[][] codigos;
    private int[] contador;
    private static final int MAX_SEM = 10;
    private static final int MAX_MAT = 20;
    private ListaEnlazada<String> historialMaterias;

    public Estudiante(String nombre, String id, String email, int semestre) {
        super(nombre, id, email);
        this.semestre = semestre;
        this.notas = new Double[10][20];
        this.codigos = new String[10][20];
        this.contador = new int[10];
        this.historialMaterias = new ListaEnlazada<>();
    }

    public boolean registrarNota(int semIdx, String codigoMateria, double nota) {
        if (semIdx < 0 || semIdx >= 10) return false;
        for (int j = 0; j < this.contador[semIdx]; j++) {
            if (codigoMateria.equals(this.codigos[semIdx][j])) {
                this.notas[semIdx][j] = nota;
                return true;
            }
        }
        if (this.contador[semIdx] >= 20) return false;
        this.codigos[semIdx][this.contador[semIdx]] = codigoMateria;
        this.notas[semIdx][this.contador[semIdx]] = nota;
        this.contador[semIdx]++;
        return true;
    }

    public double promedioPorSemestre(int semIdx) {
        if (semIdx < 0 || semIdx >= 10 || this.contador[semIdx] == 0) return 0.0;
        double suma = 0.0;
        for (int j = 0; j < this.contador[semIdx]; j++) suma += this.notas[semIdx][j];
        return suma / this.contador[semIdx];
    }

    public double promedioAcumulado() {
        double suma = 0.0;
        int total = 0;
        for (int i = 0; i < 10; i++)
            for (int j = 0; j < this.contador[i]; j++) { suma += this.notas[i][j]; total++; }
        return total > 0 ? suma / total : 0.0;
    }

    public boolean aproboMateria(String codigoMateria) {
        for (int i = 0; i < 10; i++)
            for (int j = 0; j < this.contador[i]; j++)
                if (codigoMateria.equals(this.codigos[i][j]) && this.notas[i][j] >= 3.0) return true;
        return false;
    }

    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n============================================================\n");
        sb.append("           REPORTE ACADEMICO\n");
        sb.append("============================================================\n");
        sb.append("Estudiante : ").append(this.getNombre()).append("\n");
        sb.append("ID         : ").append(this.getId()).append("\n");
        sb.append("Email      : ").append(this.getEmail()).append("\n");
        sb.append("Semestre   : ").append(this.semestre).append("\n\n");
        int aprobadas = 0, reprobadas = 0;
        for (int i = 0; i < 10; i++) {
            if (this.contador[i] == 0) continue;
            sb.append("Semestre ").append(i + 1).append(":\n");
            for (int j = 0; j < this.contador[i]; j++) {
                String estado = this.notas[i][j] >= 3.0 ? "APROBADA" : "REPROBADA";
                sb.append(String.format("  %-8s : %.1f  [%s]%n", this.codigos[i][j], this.notas[i][j], estado));
                if (this.notas[i][j] >= 3.0) aprobadas++; else reprobadas++;
            }
            sb.append(String.format("  Promedio semestre: %.2f%n%n", this.promedioPorSemestre(i)));
        }
        sb.append("=== RESUMEN ===\n");
        sb.append(String.format("Promedio acumulado : %.2f%n", this.promedioAcumulado()));
        sb.append("Materias aprobadas : ").append(aprobadas).append("\n");
        sb.append("Materias reprobadas: ").append(reprobadas).append("\n");
        return sb.toString();
    }

    public void agregarHistorial(String codigo) {
        if (!this.historialMaterias.contiene(codigo)) this.historialMaterias.agregar(codigo);
    }

    public ListaEnlazada<String> getHistorialMaterias() { return this.historialMaterias; }

    @Override
    public void mostrarInformacion() {
        System.out.println("ID      : " + this.getId());
        System.out.println("Nombre  : " + this.getNombre());
        System.out.println("Email   : " + this.getEmail());
        System.out.println("Semestre: " + this.semestre);
        System.out.printf("Promedio: %.2f%n", this.promedioAcumulado());
    }

    public int getSemestre() { return this.semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }
}
