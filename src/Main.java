//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      StartStopThread thread1 = new StartStopThread();
      thread1.start();
      try {
           Thread.sleep(2);
           thread1.setStopFlag(true);
      } catch (Exception e) {
          System.out.println(e);
      }
    }
}