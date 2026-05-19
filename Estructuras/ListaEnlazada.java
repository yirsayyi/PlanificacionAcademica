package Estructuras;

public class ListaEnlazada<T> {
   private Nodo<T> cabeza = null;
   private int tamanio = 0;

   public ListaEnlazada() {
   }

   public void agregar(T var1) {
      Nodo var2 = new Nodo(var1);
      if (this.cabeza == null) {
         this.cabeza = var2;
      } else {
         Nodo var3;
         for(var3 = this.cabeza; var3.siguiente != null; var3 = var3.siguiente) {
         }

         var3.siguiente = var2;
      }

      ++this.tamanio;
   }

   public boolean eliminar(T var1) {
      if (this.cabeza == null) {
         return false;
      } else if (this.cabeza.dato.equals(var1)) {
         this.cabeza = this.cabeza.siguiente;
         --this.tamanio;
         return true;
      } else {
         for(Nodo var2 = this.cabeza; var2.siguiente != null; var2 = var2.siguiente) {
            if (var2.siguiente.dato.equals(var1)) {
               var2.siguiente = var2.siguiente.siguiente;
               --this.tamanio;
               return true;
            }
         }

         return false;
      }
   }

   public boolean contiene(T var1) {
      for(Nodo var2 = this.cabeza; var2 != null; var2 = var2.siguiente) {
         if (var2.dato.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public T obtener(int var1) {
      if (var1 >= 0 && var1 < this.tamanio) {
         Nodo var2 = this.cabeza;

         for(int var3 = 0; var3 < var1; ++var3) {
            var2 = var2.siguiente;
         }

         return (T) var2.dato;
      } else {
         return null;
      }
   }

   public boolean estaVacia() {
      return this.cabeza == null;
   }

   public int getTamanio() {
      return this.tamanio;
   }

   public String toString() {
      if (this.cabeza == null) {
         return "[]";
      } else {
         StringBuilder var1 = new StringBuilder("[");

         for(Nodo var2 = this.cabeza; var2 != null; var2 = var2.siguiente) {
            var1.append(var2.dato);
            if (var2.siguiente != null) {
               var1.append(" -> ");
            }
         }

         return var1.append("]").toString();
      }
   }

   private static class Nodo<T> {
      T dato;
      Nodo<T> siguiente;

      Nodo(T var1) {
         this.dato = var1;
         this.siguiente = null;
      }
   }
}
