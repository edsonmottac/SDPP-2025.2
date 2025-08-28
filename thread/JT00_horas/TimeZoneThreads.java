package JT00_horas;

// TimeZoneThreads.java
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

public class TimeZoneThreads {
    public static void main(String[] args) {
        String[] zonas = {
            "America/Sao_Paulo",
            "Europe/London",
            "Asia/Tokyo",
            "America/New_York"
        };

        for (String zona : zonas) {
            Thread t = new Thread(() -> {
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
                ThreadLocalRandom rnd = ThreadLocalRandom.current();

                while (true) {
                    String hora = ZonedDateTime.now(ZoneId.of(zona)).format(fmt);
                    System.out.printf("[%s] %s%n", zona, hora);

                    // intervalo aleatório (1200–2800 ms) a cada iteração
                    int pause = rnd.nextInt(1200, 2801);
                    try { Thread.sleep(pause); } catch (InterruptedException e) { return; }
                }
            }, zona + "-Thread");
            t.start();
        }
    }
}
