package Modelo;

import Estructuras.ListaEnlazada;
import java.util.LinkedList;
import java.util.Queue;

public class Materia {
    private String codigo;
    private String nombre;
    private int cuposMaximos;
    private int cuposOcupados;
    private int creditos;
    private ListaEnlazada<String> prerequisitos;
    private ListaEnlazada<String> estudiantesInscritos;
    private Queue<String> colaEspera;

    public Materia(String codigo, String nombre, int cuposMaximos, int creditos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cuposMaximos = cuposMaximos;
        this.cuposOcupados = 0;
        this.creditos = creditos;
        this.prerequisitos = new ListaEnlazada<>();
        this.estudiantesInscritos = new ListaEnlazada<>();
        this.colaEspera = new LinkedList<>();
    }

    public boolean tieneCupo() { return this.cuposOcupados < this.cuposMaximos; }

    public boolean inscribir(String idEstudiante) {
        if (!this.tieneCupo()) return false;
        this.estudiantesInscritos.agregar(idEstudiante);
        this.cuposOcupados++;
        return true;
    }

    public String cancelarInscripcion(String idEstudiante) {
        if (!this.estudiantesInscritos.eliminar(idEstudiante)) return null;
        this.cuposOcupados--;
        if (!this.colaEspera.isEmpty()) {
            String siguiente = this.colaEspera.poll();
            this.inscribir(siguiente);
            return siguiente;
        }
        return null;
    }

    public void agregarColaEspera(String idEstudiante) { this.colaEspera.add(idEstudiante); }
    public void agregarPrerequisito(String codigo) { this.prerequisitos.agregar(codigo); }
    public boolean estaInscrito(String id) { return this.estudiantesInscritos.contiene(id); }

    public String getCodigo() { return this.codigo; }
    public String getNombre() { return this.nombre; }
    public int getCuposMaximos() { return this.cuposMaximos; }
    public int getCuposOcupados() { return this.cuposOcupados; }
    public int getCuposRestantes() { return this.cuposMaximos - this.cuposOcupados; }
    public int getCreditos() { return this.creditos; }
    public ListaEnlazada<String> getPrerequisitos() { return this.prerequisitos; }
    public ListaEnlazada<String> getEstudiantesInscritos() { return this.estudiantesInscritos; }
    public Queue<String> getColaEspera() { return this.colaEspera; }

    @Override
    public String toString() {
        return String.format("[%s] %s | Creditos: %d | Cupos: %d/%d",
            this.codigo, this.nombre, this.creditos, this.getCuposRestantes(), this.cuposMaximos);
    }
}
