import java.util.concurrent.Callable;

public class Test {
    public static void main(String[] args) {
        // 启动线程
        new MyThread().start();
    }

    public static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.println("线程执行中");
        }
    }

    public class MyTask implements Runnable {
        @Override
        public void run() {
            System.out.println("线程执行中");
        }
    }

    public class MyTask1 implements Callable<Integer> {
        @Override
        public Integer call() throws Exception {
            return 100;
        }
    }

}