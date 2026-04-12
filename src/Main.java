import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MinHeap heap = new MinHeap();

        int opcion = 0;

        do {
            System.out.println("\n===== MENU MIN HEAP =====");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Extraer minimo");
            System.out.println("3. Ver minimo");
            System.out.println("4. Mostrar heap");
            System.out.println("5. Heapify (crear desde lista)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            if (!sc.hasNextInt()) {
                System.out.println("Entrada invalida.");
                sc.next();
                continue;
            }

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese valor: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida.");
                        sc.next();
                        break;
                    }
                    int valor = sc.nextInt();
                    heap.insertar(valor);
                    System.out.println("Elemento insertado.");
                    break;

                case 2:
                    try {
                        int min = heap.extraerMin();
                        System.out.println("Elemento extraido: " + min);
                    } catch (Exception e) {
                        System.out.println("El heap esta vacio.");
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Minimo: " + heap.obtenerMin());
                    } catch (Exception e) {
                        System.out.println("El heap esta vacio.");
                    }
                    break;

                case 4:
                    System.out.print("Heap: ");
                    heap.imprimir();
                    break;

                case 5:
                    ArrayList<Integer> lista = new ArrayList<>();

                    System.out.print("Cuantos elementos desea ingresar: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida.");
                        sc.next();
                        break;
                    }

                    int n = sc.nextInt();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Elemento " + (i + 1) + ": ");

                        if (!sc.hasNextInt()) {
                            System.out.println("Entrada invalida.");
                            sc.next();
                            i--; // 🔥 repite el mismo índice
                            continue;
                        }

                        lista.add(sc.nextInt());
                    }

                    heap.heapify(lista);
                    System.out.println("Heap construido con heapify.");
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 6);

        sc.close();
    }
}