public class Docente extends Trabajador{
    private int aniosAntiguedad;
    private String gradoCientifico;

    public Docente(){
        super();
        aniosAntiguedad = 0;
        gradoCientifico = "";
    }

    public Docente(String nombre, String nit, String direccion, double salarioBase, int horasAusencias, int aniosAntiguedad, String gradoCientifico){
        super(nombre, nit, direccion, salarioBase, horasAusencias);
        this.aniosAntiguedad = aniosAntiguedad;
        this.gradoCientifico = gradoCientifico;
    }

    public int getAniosAntiguedad(){
        return aniosAntiguedad;
    }

    public void setAniosAntiguedad(int aniosAntiguedad){
        this.aniosAntiguedad = aniosAntiguedad;
    }

    public String getGradoCientifico(){
        return gradoCientifico;
    }

    public void setGradoCientifico(String gradoCientifico){
        this.gradoCientifico = gradoCientifico;
    }

    public double plusAntiguedad(){
        if (aniosAntiguedad >= 5) {
            return (aniosAntiguedad / 5) * 20;
        }
        return 0.0;
    }

    public double plusGradoCientifico(){
        if (gradoCientifico.equals("Master")){
            return 80;
        }
        if (gradoCientifico.equals("Doctor")){
            return 120;
        }
        return 0;
    }
    
    public double calcularSalario(){
        return super.calcularSalario() + plusAntiguedad() + plusGradoCientifico();
    }

    public String toString(){
        return super.toString() + " - DOCENTE";
    }
}