package JT02_multiplas;

public class NumberPrinter implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
            try {
                Thread.sleep(500); // Pausa para simular trabalho
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

