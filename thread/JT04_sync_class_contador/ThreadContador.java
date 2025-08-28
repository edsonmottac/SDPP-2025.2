package JT04_sync_class_contador;

public class ThreadContador implements Runnable {
    @Override
    public void run() {
        ContadorCompartilhado.incrementar();
    }

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            Thread thread = new Thread(new ThreadContador(), "Thread-" + i);
            thread.start();
        }
    }
}
