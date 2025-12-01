package ui;

import data.GestorUnidades;
import model.UnidadOperativa; // Se puede usar UnidadOperativa como tipo general

/**
 * Clase principal que ejecuta el programa SalmonttApp.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("🐟 Iniciando SalmonttApp - Creación de Jerarquías de Clases 🐟");
        System.out.println("---------------------------------------------------------------");

        // 1. Instanciar el GestorUnidades
        GestorUnidades gestor = new GestorUnidades();

        // 2. Llamar al método para crear las instancias de prueba
        // Se pueden recibir como un arreglo de UnidadOperativa o Object, como se definió en GestorUnidades.
        Object[] unidades = gestor.crearInstanciasDePrueba();

        System.out.println("Unidades Operativas Creadas:");
        System.out.println("---------------------------------------------------------------");

        // 3. Mostrar los objetos creados por consola usando toString()
        for (Object unidad : unidades) {
            // Se realiza un cast a UnidadOperativa (si GestorUnidades devolviera Object[]),
            // pero si la clase principal no necesita saber el tipo específico,
            // simplemente se llama a toString()
            System.out.println(unidad.toString());
        }

        System.out.println("---------------------------------------------------------------");
        System.out.println("✅ Ejecución finalizada. Herencia y sobreescritura verificadas.");
    }
}