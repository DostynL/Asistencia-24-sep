public class Trabajador {
    private String nombre;
    private String nit;
    private String direccion;
    protected double salarioBase;
    private int horasAusencias;

    public Trabajador(){
        nombre = "";
        nit = "";
        direccion = "";
        salarioBase = 0.0;
        horasAusencias = 0;
    }
    
    public Trabajador (String nombre, String nit, String direccion, double salarioBase, int horasAusencias){
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.salarioBase = salarioBase;
        this.horasAusencias = horasAusencias;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getNIT(){
        return nit;
    }
    
    public void setNIT(String nit){
        this.nit = nit;
    }
    
    public String getDireccion(){
        return direccion;
    }
    
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    
    public double getSalarioBase(){
        return salarioBase;
    }
    
    public void setSalarioBase(double salarioBase){
        this.salarioBase = salarioBase;
    }
    
    public int getHorasAusencias(){
        return horasAusencias;
    }
    
    public void setHorasAusencias(int horasAusencias){
        this.horasAusencias = horasAusencias;
    }

    public double tarifaHoraria(){
        return salarioBase / 192;
    }

    public double descuentoPorAusencias(){
        return tarifaHoraria() * horasAusencias;
    }
    
    public double calcularSalario(){
        return salarioBase - descuentoPorAusencias();
    }

    public String toString(){
        return "Nombre: " + nombre + ", NIT: " + nit + ", Salario: " + calcularSalario();
    }
}