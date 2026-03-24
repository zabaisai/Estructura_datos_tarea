// Nombre: Isaí Zabala
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Principal {

    public static void main(String[] args) {
        System.out.println("Nombre del estudiante: Isaí Zabala");

        ListaPalabras lista1 = new ListaPalabras();
        ListaPalabras lista2 = new ListaPalabras();

        cargarArchivoEnLista("archivo1.txt", lista1);
        cargarArchivoEnLista("archivo2.txt", lista2);

        lista1.mostrarLista("LISTA DEL ARCHIVO 1");
        lista2.mostrarLista("LISTA DEL ARCHIVO 2");

        ListaPalabras.mostrarInterseccion(lista1, lista2);

        ListaPalabras union = ListaPalabras.unirListas(lista1, lista2);
        union.mostrarOrdenadaPorFrecuenciaDesc();
    }

    public static void cargarArchivoEnLista(String nombreArchivo, ListaPalabras lista) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                linea = limpiarTexto(linea);
                String[] palabras = linea.split("\\s+");

                for (String palabra : palabras) {
                    if (!palabra.isEmpty()) {
                        lista.insertarPalabra(palabra);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + nombreArchivo);
            System.out.println(e.getMessage());
        }
    }

    public static String limpiarTexto(String texto) {
        texto = texto.toLowerCase();
        texto = texto.replaceAll("[^a-záéíóúñü0-9\\s]", " ");
        return texto;
    }
}