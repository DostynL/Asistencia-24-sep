public class NoDocente extends Trabajador {
    private int cantidadFeriados;
    
    public NoDocente() {
        super();
        cantidadFeriados = 0;
    }
    
    public NoDocente(String nombre, String nit, String direccion, double salarioBase, int horasAusencias, int cantidadFeriados) {
        super(nombre, nit, direccion, salarioBase, horasAusencias);
        this.cantidadFeriados = cantidadFeriados;
    }
    
    public int getCantidadFeriados() {
        return cantidadFeriados;
    }
    
    public void setCantidadFeriados(int cantidadFeriados) {
        this.cantidadFeriados = cantidadFeriados;
    }
    
    public double tarifaDiaria() {
        return salarioBase / 24;
    }
    
    public double extrasPorFeriados() {
        return tarifaDiaria() * 2 * cantidadFeriados;
    }
    
    public double calcularSalario() {
        return super.calcularSalario() + extrasPorFeriados();
    }

    public String toString(){
        return super.toString() + " - NO DOCENTE";
    }
}