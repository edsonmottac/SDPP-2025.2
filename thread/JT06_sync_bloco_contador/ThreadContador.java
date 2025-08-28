package JT06_sync_bloco_contador;

public class ThreadContador {
    public static void main(String[] args) {
        RecursoCompartilhado recurso = new RecursoCompartilhado();

        // Criando e iniciando múltiplas threads
        for (int i = 0; i < 1000; i++) {
            new Thread(() -> recurso.incrementar(), "Thread-" + i).start();
        }
    }
}
