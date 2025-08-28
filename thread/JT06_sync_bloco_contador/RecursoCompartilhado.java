package JT06_sync_bloco_contador;

public class RecursoCompartilhado {
    private int contador = 0;

    public void incrementar() {
        
        // Bloco de código sincronizado
        synchronized (this) {
            contador++;
            System.out.println("Contador: " + contador + " - " +
                               Thread.currentThread().getName());

        }

        // Processamento fora do bloco sincronizado
        try {
            Thread.sleep(10); // Processamento
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public int getContador() {
        return contador;
    }
}
