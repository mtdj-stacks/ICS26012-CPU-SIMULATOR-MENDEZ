package input;

public class ProcessInput {
    public String[] pid;
    public int[] arrival;
    public int[] burst;
    public int[] priority;

    public ProcessInput(int count) {
        pid = new String[count];
        arrival = new int[count];
        burst = new int[count];
        priority = new int[count];
    }
}
