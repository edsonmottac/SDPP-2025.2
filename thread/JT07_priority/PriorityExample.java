package JT07_priority;

public class PriorityExample {
    public static void main(String[] args) {
        // Criando e iniciando a thread de baixa prioridade
        Thread lowPriorityThread = new Thread(() -> executar("Thread01", Thread.currentThread().getPriority()), 
                                              "Thread de Baixa Prioridade");
        lowPriorityThread.setPriority(Thread.MIN_PRIORITY); // Prioridade 1

        // Criando e iniciando a thread de alta prioridade
        Thread highPriorityThread = new Thread(() -> executar("Thread02", Thread.currentThread().getPriority()), 
                                               "Thread de Alta Prioridade");
        highPriorityThread.setPriority(Thread.MAX_PRIORITY); // Prioridade 10

        // Iniciando as threads
        lowPriorityThread.start();
        highPriorityThread.start();
    }

    // Método auxiliar para execução das threads
    private static void executar(String nome, int prioridade) {
        for (int i = 0; i < 20; i++) {
            System.out.println(nome + " com prioridade " + prioridade + " executando: " + i);
        }
    }
}

