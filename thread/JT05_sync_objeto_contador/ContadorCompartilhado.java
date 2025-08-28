package JT05_sync_objeto_contador;

public class ContadorCompartilhado {
    private static int contador = 0;

    public synchronized static void incrementar() {
        contador++;
        System.out.println("Contador: " + contador +
                           " por " + Thread.currentThread().getName());
    }
    // Método para obter o valor atual do contador
    public int getValor() {
        return contador;
    }
}    

