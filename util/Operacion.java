package util;

import Modelo.Estudiante;

public class Operacion {
   private Tipo tipo;
   private String descripcion;
   private String idEstudiante;
   private String codigoMateria;
   private int semestreIdx;
   private double notaAnterior;
   private Estudiante estudianteEliminado;
   private boolean[][] estadoHorario;
   private String nombreAula;

   public Operacion(Tipo var1, String var2) {
      this.tipo = var1;
      this.descripcion = var2;
   }

   public Tipo getTipo() {
      return this.tipo;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public String getIdEstudiante() {
      return this.idEstudiante;
   }

   public void setIdEstudiante(String var1) {
      this.idEstudiante = var1;
   }

   public String getCodigoMateria() {
      return this.codigoMateria;
   }

   public void setCodigoMateria(String var1) {
      this.codigoMateria = var1;
   }

   public int getSemestreIdx() {
      return this.semestreIdx;
   }

   public void setSemestreIdx(int var1) {
      this.semestreIdx = var1;
   }

   public double getNotaAnterior() {
      return this.notaAnterior;
   }

   public void setNotaAnterior(double var1) {
      this.notaAnterior = var1;
   }

   public Estudiante getEstudianteEliminado() {
      return this.estudianteEliminado;
   }

   public void setEstudianteEliminado(Estudiante var1) {
      this.estudianteEliminado = var1;
   }

   public boolean[][] getEstadoHorario() {
      return this.estadoHorario;
   }

   public void setEstadoHorario(boolean[][] var1) {
      this.estadoHorario = var1;
   }

   public String getNombreAula() {
      return this.nombreAula;
   }

   public void setNombreAula(String var1) {
      this.nombreAula = var1;
   }

   public static enum Tipo {
      INSCRIBIR_ESTUDIANTE,
      CANCELAR_INSCRIPCION,
      REGISTRAR_NOTA,
      ELIMINAR_ESTUDIANTE,
      CAMBIAR_HORARIO;

      private Tipo() {
      }
   }
}
