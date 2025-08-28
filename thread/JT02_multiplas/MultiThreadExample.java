package JT02_multiplas;

public class MultiThreadExample {
    public static void main(String args[]) {
        Thread thread1 = new Thread(new NumberPrinter());
        Thread thread2 = new Thread(new LetterPrinter());

        thread1.start();
        thread2.start();
    }
}
