import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    static int sayiOku(Scanner sc, int min) {
        while (true) {
            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Lutfen sayi girin.");
                continue;
            }
            int n = sc.nextInt();
            if (n >= min) {
                return n;
            }
            System.out.println("Deger en az " + min + " olmali.");
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("CPU CIZELGELEME SIMULASYONU");
        System.out.print("Surec sayisi: ");
        int n = sayiOku(sc, 1);

        List<Surec> surecler = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.print("P" + i + " gelis ve sure: ");
            int gelis = sayiOku(sc, 0);
            int sure = sayiOku(sc, 1);
            surecler.add(new Surec("P" + i, gelis, sure));
        }

        System.out.print("Quantum (Round Robin): ");
        int quantum = sayiOku(sc, 1);
        System.out.println();

        List<Scheduler> algoritmalar = new ArrayList<>();
        algoritmalar.add(new FCFS());
        algoritmalar.add(new SJF());
        algoritmalar.add(new RoundRobin(quantum));

        Scheduler enIyi = null;
        for (Scheduler s : algoritmalar) {
            s.run(surecler);
            s.printResult();
            if (enIyi == null || s.averageWaiting() < enIyi.averageWaiting()) {
                enIyi = s;
            }
        }
        System.out.println("En dusuk ortalama bekleme: " + enIyi.getName());
        sc.close();
    }
}
