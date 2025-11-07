
import java.util.ArrayDeque;
import java.util.Queue;

public class HistorialNativo {
    private Queue<String> historial = new ArrayDeque<>();

    public void agregar(String registro) {
        historial.offer(registro);
    }

    public void mostrar() {
        if (historial.isEmpty()) {
            System.out.println("No hay historial.");
            return;
        }
        System.out.println("\nHISTORIAL (Nativo):");
        for (String item : historial) {
            System.out.println(item);
        }
    }

    public void limpiar() {
        historial.clear();
    }
}
