public class PriorityExample {
    public static void main(String[] args) {
        // Thread com prioridade baixa
        Thread lowPriorityThread = new Thread(() -> {
            for (int i = 0; i < 20; i++) {
                System.out.println(" Thread01 com prioridade " + 
                                   Thread.currentThread().getPriority() + " executando: " + i);
            }
        }, "Thread de Baixa Prioridade");
        lowPriorityThread.setPriority(Thread.MIN_PRIORITY); // Prioridade 1

        // Thread com prioridade alta
        Thread highPriorityThread = new Thread(() -> {
            for (int i = 0; i < 20; i++) {
                System.out.println(" Thread02 com prioridade " + 
                                   Thread.currentThread().getPriority() + " executando." + i);
            }
        }, "Thread de Alta Prioridade");
        highPriorityThread.setPriority(Thread.MAX_PRIORITY); // Prioridade 10

        // Iniciar as threads
        lowPriorityThread.start();
        highPriorityThread.start();
    }
}
