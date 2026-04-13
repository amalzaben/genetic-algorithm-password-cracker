public class Result {
   private boolean success;
    private int generations;
    private long timeMs;

    public Result(boolean success, int generations, long timeMs ) {
        this.success = success;
        this.generations=generations;
        this.timeMs=timeMs;
    }

    public boolean isSuccess() {
        return success;
    }


    public int getGenerations() {
        return generations;
    }


    public long getTimeMs() {
        return timeMs;
    }

}
