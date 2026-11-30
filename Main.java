/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package estructura.colas;

/**
 * Clase principal para probar la cola FIFO en consola.
 * @author viole
 */
public class Main {

    /**
     * Ejecuta una secuencia de inserciones y extracciones para comprobar FIFO.
     *
     * @param args Argumentos de ejecución.
     */
    public static void main(String[] args) {
        Cola<String> colaImpresion = new Cola<>();

        System.out.println("¿Esta vacia al inicio? " + colaImpresion.isEmpty());

        // 1. Insertamos varios elementos: entran por el final
        System.out.println("\n--- Enviando documentos a la cola (enqueue) ---");
        colaImpresion.enqueue("Doc1_Tarea.pdf");
        colaImpresion.enqueue("Doc2_Horario.png");
        colaImpresion.enqueue("Doc3_Proyecto.docx");

        System.out.println("Elementos en cola: " + colaImpresion.size());
        System.out.println("Siguiente en salir (peek, sin quitar): " + colaImpresion.peek());

        // 2. Extraemos elementos: salen por el frente en el mismo orden en que entraron
        System.out.println("\n--- Imprimiendo documentos (dequeue - orden FIFO) ---");
        while (!colaImpresion.isEmpty()) {
            String documentoActual = colaImpresion.dequeue();
            System.out.println("Salio: " + documentoActual + " | Quedan: " + colaImpresion.size());
        }

        System.out.println("\n¿Esta vacia al final? " + colaImpresion.isEmpty());

        // 3. Prueba de seguridad cuando intentas sacar de una cola vacía
        try {
            colaImpresion.dequeue();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
