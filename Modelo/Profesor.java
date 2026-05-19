package Modelo;

public class Profesor extends Persona {
    private String departamento;

    public Profesor(String var1, String var2, String var3, String var4) {
        super(var1, var2, var3);
        this.departamento = var4;
    }

    public void mostrarInformacion() {
        System.out.println("ID           : " + this.getId());
        System.out.println("Nombre       : " + this.getNombre());
        System.out.println("Email        : " + this.getEmail());
        System.out.println("Departamento : " + this.departamento);
    }

    public String getDepartamento() {
        return this.departamento;
    }

    public void setDepartamento(String var1) {
        this.departamento = var1;
    }
}
