import java.util.ArrayList;
import java.util.List;

public abstract class Scheduler {

        public static class Slice {
        public final String pid;
        public final int start;
        public final int end;

        public Slice(String pid, int start, int end) {
            this.pid = pid;
            this.start = start;
            this.end = end;
        }
    }

    protected final List<Slice> gantt = new ArrayList<>();
    protected List<Surec> surecler;

    public abstract String getName();

        protected abstract void schedule(List<Surec> surecler);

    public void run(List<Surec> input) {
        surecler = new ArrayList<>();
        for (Surec p : input) {
            surecler.add(p.copy());
        }
        gantt.clear();
        schedule(surecler);
    }

        protected void addSlice(String pid, int start, int end) {
        if (!gantt.isEmpty()) {
            Slice last = gantt.get(gantt.size() - 1);
            if (last.pid.equals(pid) && last.end == start) {
                gantt.set(gantt.size() - 1, new Slice(pid, last.start, end));
                return;
            }
        }
        gantt.add(new Slice(pid, start, end));
    }

    public List<Surec> getProcesses() { return surecler; }

    public double averageWaiting() {
        double sum = 0;
        for (Surec p : surecler) sum += p.waiting();
        return sum / surecler.size();
    }

    public double averageTurnaround() {
        double sum = 0;
        for (Surec p : surecler) sum += p.turnaround();
        return sum / surecler.size();
    }

    public void printResult() {
        System.out.println(getName());

        StringBuilder bar = new StringBuilder("|");
        StringBuilder times = new StringBuilder();
        for (Slice s : gantt) {
            String label = pad(s.pid, (s.end - s.start) * 2);
            bar.append(label).append("|");
            times.append(pad(String.valueOf(s.start), label.length() + 1));
        }
        times.append(gantt.get(gantt.size() - 1).end);
        System.out.println(bar);
        System.out.println(times);
        System.out.printf("Ort. bekleme: %.2f   Ort. donus: %.2f%n",
                averageWaiting(), averageTurnaround());
        System.out.println();
    }

    private static String pad(String text, int width) {
        StringBuilder sb = new StringBuilder(text);
        while (sb.length() < width) sb.append(' ');
        return sb.toString();
    }
}
