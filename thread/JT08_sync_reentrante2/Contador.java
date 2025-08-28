package JT08_sync_reentrante2;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Contador {
    private int valor = 0;
    private final Lock lock = new ReentrantLock(); // Criando a trava

    public void incrementar() {
        if (lock.tryLock()) {
            try {
                valor++; // Incrementando o valor do contador
                System.out.println("Incrementando. Valor atual: " + valor);
            } finally {
                lock.unlock();
            }
        } else {
            System.out.println("Não foi possível incrementar. A trava está ocupada, tente novamente mais tarde.");
        }
    }

    public void decrementar() {
        if (lock.tryLock()) {
            try {
                if (valor > 0) {
                    valor--; // Decrementando o valor do contador
                    System.out.println("Decrementando. Valor atual: " + valor);
                } else {
                    System.out.println("Não é possível decrementar. O valor já está em 0.");
                }
            } finally {
                lock.unlock();
            }
        } else {
            System.out.println("Não foi possível decrementar. A trava está ocupada, tente novamente mais tarde.");
        }
    }

    // Método para obter o valor atual do contador de forma segura
    public int getValor() {
        lock.lock();
        try {
            return valor; // Retornando o valor atual do contador
        } finally {
            lock.unlock();
        }
    }
}
