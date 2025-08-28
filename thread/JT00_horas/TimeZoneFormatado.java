package JT00_horas;

// TimeZoneThreadsPretty.java
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class TimeZoneFormatado {
    // limpa tela 
    static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void main(String[] args) throws InterruptedException {
        List<String> zonas = Arrays.asList(
            "America/Sao_Paulo",
            "Europe/London",
            "Asia/Tokyo",
            "America/New_York"
        );

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
        Map<String,String> ultimas = new ConcurrentHashMap<>(); // mapeia as ultimas horas
        AtomicBoolean rodando = new AtomicBoolean(true); //  guarda um boolean (true/false) compartilhado entre threads.

        // 1) workers: uma thread por zona atualizando o horário
        var workers = zonas.stream().map(z -> {
            Thread t = new Thread(() -> {
                while (rodando.get()) {
                    String hora = ZonedDateTime.now(ZoneId.of(z)).format(fmt);
                    ultimas.put(z, hora);
                    try { Thread.sleep(300); } catch (InterruptedException e) { return; }
                }
            }, "tz-" + z);
            t.start();
            return t;
        }).toList();

        // 2) Mostra tabela formatada
        int ciclos = 8; 
        for (int i = 0; i < ciclos; i++) {
            clear();
            System.out.println("=== Horas por fuso (atualização " + (i+1) + "/" + ciclos + ") ===");
            System.out.println("-----------------------------------------------");
            System.out.printf("%-22s | %s%n", "Zona", "Hora");
            System.out.println("-----------------------------------------------");
            for (String z : zonas) {
                String hora = ultimas.getOrDefault(z, "--:--:--");
                System.out.printf("%-22s | %s%n", z, hora);
            }
            System.out.println("-----------------------------------------------");
            Thread.sleep(1000); // taxa de refresh da tabela
        }

        
        rodando.set(false);
        for (Thread t : workers) t.join(); // Aguarda as thread finalizarem
        System.out.println("\nPronto.");
    }
}
