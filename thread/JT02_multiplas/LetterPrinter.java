package JT02_multiplas;

public class LetterPrinter implements Runnable {
    public void run() {
        for (char c = 'A'; c <= 'E'; c++) {
            System.out.println("Letter: " + c);
            try {
                Thread.sleep(500); // Pausa para simular trabalho
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
