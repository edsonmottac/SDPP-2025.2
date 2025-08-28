
import java.util.Timer;
import java.util.TimerTask;

public class PreemptiveExample {
    public static void main(String[] args) {
        
        final Thread mainThread = Thread.currentThread();
        
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                System.out.println("Interrompa à thread principal.");
                mainThread.interrupt();

                for (int i = 0; i < 10; i++) {
                    System.out.println("EExecutando Thread Secundaria: " + i);
                }
            }
        };

        Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(task, 1000, 1000);

        try {
            for (int i = 0; i < Integer.MAX_VALUE; i++) {
                System.out.println("Executando operação número: " + i);
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread principal foi interrompida.");
        } finally {
            timer.cancel();
        }
        System.out.println("Thread principal encerrando execução.");
    }
}
