import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Integer> heap;

    // Constructor
    public MinHeap() {
        heap = new ArrayList<>();
    }

    // Insertar elemento
    public void insertar(int valor) {
        heap.add(valor);
        heapifyUp(heap.size() - 1);
    }

    // Subir elemento
    private void heapifyUp(int index) {
        while (index > 0) {
            int padre = (index - 1) / 2;

            if (heap.get(index) < heap.get(padre)) {
                intercambiar(index, padre);
                index = padre;
            } else {
                break;
            }
        }
    }

    // Eliminar mínimo (raíz)
    public int extraerMin() {
        if (heap.isEmpty()) {
            throw new RuntimeException("Heap vacío");
        }

        int min = heap.get(0);

        // Mover último a la raíz
        heap.set(0, heap.get(heap.size() - 1));
        heap.remove(heap.size() - 1);

        heapifyDown(0);

        return min;
    }

    // Bajar elemento
    private void heapifyDown(int index) {
        int tamaño = heap.size();

        while (true) {
            int izquierda = 2 * index + 1;
            int derecha = 2 * index + 2;
            int menor = index;

            if (izquierda < tamaño && heap.get(izquierda) < heap.get(menor)) {
                menor = izquierda;
            }

            if (derecha < tamaño && heap.get(derecha) < heap.get(menor)) {
                menor = derecha;
            }

            if (menor != index) {
                intercambiar(index, menor);
                index = menor;
            } else {
                break;
            }
        }
    }

    // Ver mínimo
    public int obtenerMin() {
        if (heap.isEmpty()) {
            throw new RuntimeException("Heap vacío");
        }
        return heap.get(0);
    }

    // Intercambiar elementos
    private void intercambiar(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    // Mostrar heap
    public void imprimir() {
        System.out.println(heap);
    }

    public void heapify(ArrayList<Integer> lista) {
        heap = lista;

        int n = heap.size();

        // Último nodo padre
        int ultimoPadre = (n / 2) - 1;

        // Aplicar downHeapify desde abajo hacia arriba
        for (int i = ultimoPadre; i >= 0; i--) {
            heapifyDown(i); // o downHeapify(i)
        }
    }

}