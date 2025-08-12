import java.util.Queue;

public class Sender implements Runnable {
    private final Queue<String> queue;

    public Sender(Queue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        String[] messages = {
            "hello everyone!",
            "java multithreading is fun",
            "this is a printer queue simulation"
        };

        for (String msg : messages) {
            synchronized (queue) {
                queue.add(msg);
                queue.notifyAll(); 
            }
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        synchronized (queue) {
            queue.add("END");
            queue.add("END");
            queue.notifyAll();
        }
    }
}
