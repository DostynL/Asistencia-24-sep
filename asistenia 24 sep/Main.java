public class Main{
    public static void main(String[] args) {
        //un docente
        Docente docente1 = new Docente("Juan Perez", "12345678", "Zona 1", 5000.0, 2, 8, "Master");
        //un no docente
        NoDocente noDocente1 = new NoDocente("Ana Gutierrez", "87654321", "Zona 5", 3000.0, 1, 3);
        
        System.out.println("DOCENTE:");
        System.out.println("Salario: " + docente1.calcularSalario());
        
        System.out.println("\nNO DOCENTE:");
        System.out.println("Salario: " + noDocente1.calcularSalario());
        
        System.out.println("\nTODOS LOS TRABAJADORES:");
        System.out.println(docente1.toString());
        System.out.println(noDocente1.toString());
    }
}