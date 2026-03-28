package umg.edu.gt.listasenlazadas.retos;

import umg.edu.gt.listasenlazadas.simple.SinglyLinkedList;

/**
 * Laboratorio de retos para obligar a extender el codigo base de las estructuras.
 */
public final class LinkedListChallenges {

    private LinkedListChallenges() {
    }

    public static void run() {
    	System.out.println("\n");
    	System.out.println("=== RETOS DE IMPLEMENTACION ===");
        
        //Conteo
        challenge1CountOccurrences();
        System.out.println("\n");
        
        // Limpieza
        challenge2Clean();
        System.out.println("\n");
        
        // Inversión
        challenge3ReverseInPlace();
        System.out.println("\n");
        
        // Duplicados
        challenge4RemoveDuplicates();
        System.out.println("\n");
    }

    private static void challenge1CountOccurrences() {
        System.out.println("Reto 1 - Conteo");
        SinglyLinkedList<String> eventos = new SinglyLinkedList<>();
        eventos.addLast("LOGIN");
        eventos.addLast("CLICK");
        eventos.addLast("LOGIN");
        eventos.addLast("SCROLL");
        eventos.addLast("LOGIN");

        System.out.println("Eventos: " + eventos);
        try {
            int totalLogins = eventos.countOccurrences("LOGIN");
            System.out.println("Resultado esperado para LOGIN: 3");
            System.out.println("Resultado: " + totalLogins);
        } catch (UnsupportedOperationException ex) {
            System.out.println("ERROR Reto 1: " + ex.getMessage());
        }
    }

    private static void challenge2Clean() {
        System.out.println("Reto 2 - Limpieza");
        SinglyLinkedList<Integer> lista = new SinglyLinkedList<>();
        lista.addLast(10);
        lista.addLast(20);
        lista.addLast(30);

        System.out.println("Lista antes de limpiar: " + lista + " | Size: " + lista.size());
        try {
            int eliminados = lista.clean();
            System.out.println("Nodos eliminados reportados: " + eliminados);
            System.out.println("Lista final: " + lista + " | Size: " + lista.size());
        } catch (UnsupportedOperationException ex) {
            System.out.println("ERROR Reto 2: " + ex.getMessage());
        }
    }

    private static void challenge3ReverseInPlace() {
        System.out.println("Reto 3 - Invertir");
        SinglyLinkedList<Integer> numeros = new SinglyLinkedList<>();
        for (int i = 1; i <= 5; i++) numeros.addLast(i);

        System.out.println("Lista original: " + numeros);
        try {
            numeros.reverseInPlace();
            System.out.println("Lista invertida: " + numeros);
        } catch (UnsupportedOperationException ex) {
            System.out.println("ERROR Reto 3: " + ex.getMessage());
        }
    }

    private static void challenge4RemoveDuplicates() {
        System.out.println("Reto 4 - Eliminar duplicados");
        SinglyLinkedList<String> letras = new SinglyLinkedList<>();
        letras.addLast("A");
        letras.addLast("B");
        letras.addLast("A");
        letras.addLast("C");
        letras.addLast("B");
        letras.addLast("D");

        System.out.println("Lista con duplicados: " + letras + " | Size: " + letras.size());
        try {
            int quitados = letras.removeDuplicates();
            System.out.println("Duplicados eliminados: " + quitados);
            System.out.println("Lista final: " + letras + " | Size: " + letras.size());
        } catch (UnsupportedOperationException ex) {
            System.out.println("ERROR Reto 4: " + ex.getMessage());
        }
    }
}