package util;

import Estructuras.Pila;
import Excepciones.PilaDeshacerVaciaException;

public class NavegadorReportes {

    private Pila<String> pilaReportes = new Pila<>();

    public NavegadorReportes() {
    }

    public void agregarReporte(String reporte) {
        this.pilaReportes.apilar(reporte);
    }

    public void reporteAnterior() {
        try {
            this.pilaReportes.desapilar();
            String anterior = this.pilaReportes.verTope();
            System.out.println("--- Reporte anterior ---");
            System.out.println(anterior);
        } catch (PilaDeshacerVaciaException e) {
            System.out.println("No hay reportes anteriores.");
        }
    }

    public boolean hayReporteAnterior() {
        return this.pilaReportes.getTamanio() > 1;
    }
}
