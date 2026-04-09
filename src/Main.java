import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // 1. PRUEBA DE INSERCIÓN
        System.out.println("=== PRUEBA INSERTAR ===");

        MinHeap heap1 = new MinHeap();

        heap1.insertar(10);
        heap1.insertar(4);
        heap1.insertar(15);
        heap1.insertar(2);
        heap1.insertar(8);

        System.out.print("Heap después de insertar: ");
        heap1.imprimir();

        // 2. PRUEBA EXTRAER MIN
        System.out.println("\n=== PRUEBA EXTRAER MIN ===");

        System.out.println("Heap actual:");
        heap1.imprimir();

        int min = heap1.extraerMin();
        System.out.println("Elemento extraído: " + min);

        System.out.print("Heap después de extraer: ");
        heap1.imprimir();

        // 3. PRUEBA HEAPIFY
        System.out.println("\n=== PRUEBA HEAPIFY ===");

        ArrayList<Integer> datos = new ArrayList<>();
        datos.add(10);
        datos.add(4);
        datos.add(15);
        datos.add(2);
        datos.add(8);
        datos.add(25);
        datos.add(3);

        MinHeap heap2 = new MinHeap();
        heap2.heapify(datos);

        System.out.print("Heap construido con heapify: ");
        heap2.imprimir();
    }
}