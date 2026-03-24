// Nombre: Isaí Zabala
public class ListaPalabras {
    Nodo primero;

    public ListaPalabras() {
        primero = null;
    }

    public boolean esVacia() {
        return primero == null;
    }

    // Inserta la palabra en orden alfabético ascendente.
    // Si ya existe, solo aumenta la frecuencia.
    public void insertarPalabra(String palabra) {
        if (palabra == null || palabra.isEmpty()) {
            return;
        }

        palabra = palabra.toLowerCase();

        if (esVacia()) {
            primero = new Nodo(palabra);
            return;
        }

        // Si va antes del primero
        if (palabra.compareTo(primero.palabra) < 0) {
            Nodo nuevo = new Nodo(palabra);
            nuevo.enlace = primero;
            primero = nuevo;
            return;
        }

        // Si es igual al primero
        if (palabra.equals(primero.palabra)) {
            primero.frecuencia++;
            return;
        }

        Nodo anterior = primero;
        Nodo actual = primero.enlace;

        while (actual != null && palabra.compareTo(actual.palabra) > 0) {
            anterior = actual;
            actual = actual.enlace;
        }

        // Si ya existe, aumentar frecuencia
        if (actual != null && palabra.equals(actual.palabra)) {
            actual.frecuencia++;
            return;
        }

        // Insertar entre anterior y actual
        Nodo nuevo = new Nodo(palabra);
        nuevo.enlace = actual;
        anterior.enlace = nuevo;
    }

    public void mostrarLista(String titulo) {
        System.out.println("\n" + titulo);
        if (esVacia()) {
            System.out.println("(lista vacía)");
            return;
        }

        Nodo p = primero;
        while (p != null) {
            System.out.println(p.palabra + " -> " + p.frecuencia);
            p = p.enlace;
        }
    }

    // Muestra palabras comunes usando la frecuencia menor
    public static void mostrarInterseccion(ListaPalabras l1, ListaPalabras l2) {
        System.out.println("\nPALABRAS COMUNES (tomando la frecuencia menor):");

        Nodo p1 = l1.primero;
        Nodo p2 = l2.primero;
        boolean hayComunes = false;

        while (p1 != null && p2 != null) {
            int cmp = p1.palabra.compareTo(p2.palabra);

            if (cmp == 0) {
                int menor = Math.min(p1.frecuencia, p2.frecuencia);
                System.out.println(p1.palabra + " -> " + menor);
                hayComunes = true;
                p1 = p1.enlace;
                p2 = p2.enlace;
            } else if (cmp < 0) {
                p1 = p1.enlace;
            } else {
                p2 = p2.enlace;
            }
        }

        if (!hayComunes) {
            System.out.println("No hay palabras comunes.");
        }
    }

    // Crea la unión sumando frecuencias
    public static ListaPalabras unirListas(ListaPalabras l1, ListaPalabras l2) {
        ListaPalabras union = new ListaPalabras();

        Nodo p1 = l1.primero;
        Nodo p2 = l2.primero;

        while (p1 != null && p2 != null) {
            int cmp = p1.palabra.compareTo(p2.palabra);

            if (cmp == 0) {
                union.insertarNodoDirectoOrdenAlfabetico(p1.palabra, p1.frecuencia + p2.frecuencia);
                p1 = p1.enlace;
                p2 = p2.enlace;
            } else if (cmp < 0) {
                union.insertarNodoDirectoOrdenAlfabetico(p1.palabra, p1.frecuencia);
                p1 = p1.enlace;
            } else {
                union.insertarNodoDirectoOrdenAlfabetico(p2.palabra, p2.frecuencia);
                p2 = p2.enlace;
            }
        }

        while (p1 != null) {
            union.insertarNodoDirectoOrdenAlfabetico(p1.palabra, p1.frecuencia);
            p1 = p1.enlace;
        }

        while (p2 != null) {
            union.insertarNodoDirectoOrdenAlfabetico(p2.palabra, p2.frecuencia);
            p2 = p2.enlace;
        }

        return union;
    }

    // Inserta un nodo ya con frecuencia dada, manteniendo orden alfabético
    private void insertarNodoDirectoOrdenAlfabetico(String palabra, int frecuencia) {
        Nodo nuevo = new Nodo(palabra);
        nuevo.frecuencia = frecuencia;

        if (esVacia() || palabra.compareTo(primero.palabra) < 0) {
            nuevo.enlace = primero;
            primero = nuevo;
            return;
        }

        Nodo anterior = primero;
        Nodo actual = primero.enlace;

        while (actual != null && palabra.compareTo(actual.palabra) > 0) {
            anterior = actual;
            actual = actual.enlace;
        }

        nuevo.enlace = actual;
        anterior.enlace = nuevo;
    }

    // Muestra la lista ordenada DESC por frecuencia
    // y en empate ASC por palabra
    public void mostrarOrdenadaPorFrecuenciaDesc() {
        System.out.println("\nUNIÓN DE LAS 2 LISTAS");
        if (esVacia()) {
            System.out.println("(lista vacía)");
            return;
        }

        ListaPalabras copia = copiarLista();

        while (!copia.esVacia()) {
            Nodo mayor = copia.buscarMayor();
            System.out.println(mayor.palabra + " -> " + mayor.frecuencia);
            copia.eliminarNodo(mayor.palabra);
        }
    }

    // Busca el nodo "mayor" según:
    // 1. mayor frecuencia
    // 2. si hay empate, menor palabra alfabéticamente
    private Nodo buscarMayor() {
        Nodo mayor = primero;
        Nodo p = primero.enlace;

        while (p != null) {
            if (p.frecuencia > mayor.frecuencia) {
                mayor = p;
            } else if (p.frecuencia == mayor.frecuencia &&
                       p.palabra.compareTo(mayor.palabra) < 0) {
                mayor = p;
            }
            p = p.enlace;
        }

        return mayor;
    }

    private void eliminarNodo(String palabra) {
        if (esVacia()) {
            return;
        }

        if (primero.palabra.equals(palabra)) {
            primero = primero.enlace;
            return;
        }

        Nodo anterior = primero;
        Nodo actual = primero.enlace;

        while (actual != null) {
            if (actual.palabra.equals(palabra)) {
                anterior.enlace = actual.enlace;
                return;
            }
            anterior = actual;
            actual = actual.enlace;
        }
    }

    private ListaPalabras copiarLista() {
        ListaPalabras copia = new ListaPalabras();
        Nodo p = primero;

        while (p != null) {
            copia.insertarNodoDirectoOrdenAlfabetico(p.palabra, p.frecuencia);
            p = p.enlace;
        }

        return copia;
    }
}
