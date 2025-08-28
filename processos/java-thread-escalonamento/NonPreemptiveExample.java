public class NonPreemptiveExample {
    public static void main(String[] args) {
        Runnable task1 = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Thread 1: " + i);
                // Cede voluntariamente
                Thread.yield();
            }
        };

        Runnable task2 = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Thread 2: " + i);
                // Cede voluntariamente
                Thread.yield();
            }
        };
        new Thread(task1).start();
        new Thread(task2).start();
    }
}
