import java.util.ArrayList;
import java.util.List;

public class FCFS extends Scheduler {

    @Override
    public String getName() { return "FCFS"; }

    @Override
    protected void schedule(List<Surec> surecler) {
        List<Surec> sirali = new ArrayList<>(surecler);
        sirali.sort((a, b) -> Integer.compare(a.getArrival(), b.getArrival()));

        int time = 0;
        for (Surec p : sirali) {
            if (time < p.getArrival()) {
                time = p.getArrival();
            }
            addSlice(p.getPid(), time, time + p.getBurst());
            time += p.getBurst();
            p.run(p.getBurst());
            p.setFinish(time);
        }
    }
}
