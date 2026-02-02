public class StartStopThread extends Thread {
    private volatile boolean stopFlag;

    public void setStopFlag(boolean stopFlag) {
        this.stopFlag = stopFlag;
    }

    public void run() {
        while (!stopFlag) {
            System.out.println("Runner is running");
        }
    }
}
