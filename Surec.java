public class Surec {
    private final String pid;
    private final int arrival;
    private final int burst;
    private int remaining;
    private int finish;

    public Surec(String pid, int arrival, int burst) {
        this.pid = pid;
        this.arrival = arrival;
        this.burst = burst;
        this.remaining = burst;
    }

    public String getPid() { return pid; }
    public int getArrival() { return arrival; }
    public int getBurst() { return burst; }
    public int getRemaining() { return remaining; }
    public int getFinish() { return finish; }

    public void run(int time) { remaining -= time; }
    public void setFinish(int finish) { this.finish = finish; }
    public boolean isDone() { return remaining == 0; }

    public int turnaround() { return finish - arrival; }
    public int waiting() { return turnaround() - burst; }

    public Surec copy() { return new Surec(pid, arrival, burst); }
}
