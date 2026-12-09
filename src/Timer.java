public class Timer {
    private long start;

    public void start() {
        start = System.currentTimeMillis();
    }

    public long stop() {
        long end = System.currentTimeMillis();
        return end - start;
    }
}