import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class RoundRobin extends Scheduler {
    private final int quantum;

    public RoundRobin(int quantum) {
        this.quantum = quantum;
    }

    @Override
    public String getName() { return "Round Robin (q=" + quantum + ")"; }

    @Override
    protected void schedule(List<Surec> surecler) {
        Queue<Surec> kuyruk = new ArrayDeque<>();
        boolean[] eklendi = new boolean[surecler.size()];
        int time = 0;
        int tamamlanan = 0;

        time = ekleGelenler(surecler, kuyruk, eklendi, time);

        while (tamamlanan < surecler.size()) {
            if (kuyruk.isEmpty()) {
                time++;
                time = ekleGelenler(surecler, kuyruk, eklendi, time);
                continue;
            }

            Surec p = kuyruk.poll();
            int sure = Math.min(quantum, p.getRemaining());
            addSlice(p.getPid(), time, time + sure);
            time += sure;
            p.run(sure);

            ekleGelenler(surecler, kuyruk, eklendi, time);

            if (p.isDone()) {
                p.setFinish(time);
                tamamlanan++;
            } else {
                kuyruk.add(p);
            }
        }
    }

    private int ekleGelenler(List<Surec> surecler, Queue<Surec> kuyruk,
                             boolean[] eklendi, int time) {
        for (int i = 0; i < surecler.size(); i++) {
            Surec p = surecler.get(i);
            if (!eklendi[i] && p.getArrival() <= time) {
                kuyruk.add(p);
                eklendi[i] = true;
            }
        }
        return time;
    }
}
