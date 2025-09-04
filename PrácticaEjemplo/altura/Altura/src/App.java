public class App {
    public static void main(String[] args) {
        System.out.println("Calculo de la altura en pulgadas y pies");
        
        // Asignar un valor a la altura en centímetros
        double centimetros = 100;
        
        // Convertir a pulgadas y pies
        double pulgadas = centimetros / 2.54;
        double pies = pulgadas / 12;
        
        // Imprimir resultados
        System.out.println("La altura en pulgadas es: " + pulgadas);
        System.out.println("La altura en pies es: " + pies);
    }
}
