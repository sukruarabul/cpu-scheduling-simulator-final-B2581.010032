import java.util.List;

public class SJF extends Scheduler {

    @Override
    public String getName() { return "SJF"; }

    @Override
    protected void schedule(List<Surec> surecler) {
        int time = 0;
        int tamamlanan = 0;

        while (tamamlanan < surecler.size()) {
            Surec secilen = null;
            for (Surec p : surecler) {
                if (!p.isDone() && p.getArrival() <= time) {
                    if (secilen == null || p.getBurst() < secilen.getBurst()) {
                        secilen = p;
                    }
                }
            }

            if (secilen == null) {
                time++;
                continue;
            }

            addSlice(secilen.getPid(), time, time + secilen.getBurst());
            time += secilen.getBurst();
            secilen.run(secilen.getBurst());
            secilen.setFinish(time);
            tamamlanan++;
        }
    }
}
