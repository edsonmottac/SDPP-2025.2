package JT03_metodo;

public class MetodoComoThread {
    
    public void metodoEspecifico() {
        System.out.println("Método específico sendo executado como thread!");
    }

    public static void main(String[] args) {
        
        MetodoComoThread exemplo = new MetodoComoThread();

        Thread thread = new Thread(() -> exemplo.metodoEspecifico());

        thread.start();
    }
}