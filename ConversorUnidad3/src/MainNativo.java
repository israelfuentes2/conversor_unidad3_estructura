
import java.util.Scanner;

public class MainNativo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HistorialNativo historial = new HistorialNativo();

        while (true) {
            System.out.println("\nCONVERSOR DE BASE NUMÉRICA (NATIVO)");
            System.out.println("1. Convertir número");
            System.out.println("2. Mostrar historial");
            System.out.println("3. Limpiar historial");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese número decimal: ");
                    int num = sc.nextInt();

                    String bin = ConversorNativo.convertir(num, 2);
                    String oct = ConversorNativo.convertir(num, 8);
                    String hex = ConversorNativo.convertir(num, 16);

                    System.out.println("Binario: " + bin);
                    System.out.println("Octal: " + oct);
                    System.out.println("Hexadecimal: " + hex);

                    historial.agregar(num + " → Bin: " + bin + ", Oct: " + oct + ", Hex: " + hex);
                }
                case 2 -> historial.mostrar();
                case 3 -> historial.limpiar();
                case 4 -> { System.out.println("Saliendo..."); return; }
                default -> System.out.println("Opción no válida.");
            }
        }
    }
}
