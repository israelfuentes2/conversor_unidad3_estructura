
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueManual<String> historial = new QueueManual<>();

        while (true) {
            System.out.println("\nCONVERSOR DE BASE NUMÉRICA (MANUAL)");
            System.out.println("1. Convertir número");
            System.out.println("2. Mostrar historial de conversiones");
            System.out.println("3. Limpiar historial");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese número decimal: ");
                    int num = sc.nextInt();

                    String bin = Conversor.convertir(num, 2);
                    String oct = Conversor.convertir(num, 8);
                    String hex = Conversor.convertir(num, 16);

                    System.out.println("Binario: " + bin);
                    System.out.println("Octal: " + oct);
                    System.out.println("Hexadecimal: " + hex);

                    historial.enqueue(num + " → Bin: " + bin + ", Oct: " + oct + ", Hex: " + hex);
                }
                case 2 -> {
                    if (historial.isEmpty()) System.out.println("No hay historial aún.");
                    else {
                        System.out.println("\nHISTORIAL:");
                        QueueManual<String> copia = new QueueManual<>();
                        while (!historial.isEmpty()) {
                            String item = historial.dequeue();
                            System.out.println(item);
                            copia.enqueue(item);
                        }
                        historial = copia;
                    }
                }
                case 3 -> {
                    historial.clear();
                    System.out.println("Historial limpiado.");
                }
                case 4 -> {
                    System.out.println("Saliendo...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opción no válida.");
            }
        }
    }
}
