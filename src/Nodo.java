// Nombre: Isaí Zabala
public class Nodo {
    String palabra;
    int frecuencia;
    Nodo enlace;

    public Nodo(String palabra) {
        this.palabra = palabra;
        this.frecuencia = 1;
        this.enlace = null;
    }
}