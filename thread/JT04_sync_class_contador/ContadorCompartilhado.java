package JT04_sync_class_contador;

public class ContadorCompartilhado {
    private static int contador = 0;

    public synchronized static void incrementar() {
        // Incrementa diretamente dentro do método sincronizado
        contador++;

        // Simula algum processamento
        try {
            Thread.sleep(10); // Simula um atraso
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Contador: " + contador +
                           " por " + Thread.currentThread().getName());
    }
}
