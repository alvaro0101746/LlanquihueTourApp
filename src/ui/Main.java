package ui;
import data.GestorServicios;

/**
 * Clase principal del sistema
 * Muestra datos en consola
 * Llama el metodo
 */

public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        gestor.mostrarServicios();
    }
}
