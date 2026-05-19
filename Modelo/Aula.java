package Modelo;

import Excepciones.HorarioConflictivoException;

public class Aula {
   private String nombre;
   private int capacidad;
   private boolean[][] horario;
   private static final String[] DIAS = new String[]{"Domingo", "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado"};

   public Aula(String var1, int var2) {
      this.nombre = var1;
      this.capacidad = var2;
      this.horario = new boolean[7][24];

      for(int var3 = 0; var3 < 7; ++var3) {
         for(int var4 = 0; var4 < 24; ++var4) {
            this.horario[var3][var4] = false;
         }
      }

   }

   public void reservar(int var1, int var2, int var3) throws HorarioConflictivoException {
      for(int var4 = var2; var4 < var2 + var3; ++var4) {
         if (var4 >= 24) {
            throw new HorarioConflictivoException("La reserva excede las 24 horas.");
         }

         if (this.horario[var1][var4]) {
            throw new HorarioConflictivoException(DIAS[var1] + " " + var4 + ":00 ya esta reservado en el aula " + this.nombre);
         }
      }

      for(int var5 = var2; var5 < var2 + var3; ++var5) {
         this.horario[var1][var5] = true;
      }

      System.out.println("Reserva exitosa: " + this.nombre + " - " + DIAS[var1] + " " + var2 + ":00 por " + var3 + " hora(s).");
   }

   public void liberar(int var1, int var2, int var3) {
      for(int var4 = var2; var4 < var2 + var3 && var4 < 24; ++var4) {
         this.horario[var1][var4] = false;
      }

      System.out.println("Horario liberado: " + DIAS[var1] + " " + var2 + ":00 en aula " + this.nombre);
   }

   public boolean consultarDisponibilidad(int var1, int var2) {
      return !this.horario[var1][var2];
   }

   public boolean[][] copiarHorario() {
      boolean[][] var1 = new boolean[7][24];

      for(int var2 = 0; var2 < 7; ++var2) {
         for(int var3 = 0; var3 < 24; ++var3) {
            var1[var2][var3] = this.horario[var2][var3];
         }
      }

      return var1;
   }

   public void restaurarHorario(boolean[][] var1) {
      for(int var2 = 0; var2 < 7; ++var2) {
         for(int var3 = 0; var3 < 24; ++var3) {
            this.horario[var2][var3] = var1[var2][var3];
         }
      }

   }

   public void mostrarHorario() {
      System.out.println("\n--- Horario Aula: " + this.nombre + " ---");
      System.out.printf("%-6s", "Hora");

      for(String var4 : DIAS) {
         System.out.printf("%-10s", var4.substring(0, 3));
      }

      System.out.println();

      for(int var5 = 7; var5 <= 20; ++var5) {
         System.out.printf("%-6s", var5 + ":00");

         for(int var6 = 0; var6 < 7; ++var6) {
            System.out.printf("%-10s", this.horario[var6][var5] ? "[OCUPADO]" : "[LIBRE]  ");
         }

         System.out.println();
      }

   }

   public String getNombre() {
      return this.nombre;
   }

   public int getCapacidad() {
      return this.capacidad;
   }

   public String toString() {
      return this.nombre + " (capacidad: " + this.capacidad + ")";
   }
}
