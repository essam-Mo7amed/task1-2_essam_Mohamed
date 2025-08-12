import java.util.Queue;

public class Printer implements Runnable {
    private final Queue<String> queue;
    private final String printerName;

    public Printer(Queue<String> queue, String printerName) {
        this.queue = queue;
        this.printerName = printerName;
    }

    @Override
    public void run() {
        while (true) {
            String message;
            synchronized (queue) {
                while (queue.isEmpty()) {
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                message = queue.poll();
            }

            if ("END".equals(message)) {
                break; 
            }

            String formattedMessage = message.substring(0, 1).toUpperCase() + message.substring(1);
            System.out.println(printerName + ": " + formattedMessage + " (length: " + message.length() + ")");
        }
    }
}
