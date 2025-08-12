import java.util.LinkedList;
import java.util.Queue;

// Main Class
public class PrinterQueueApp {
    public static void main(String[] args) throws InterruptedException {
        Queue<String> messageQueue = new LinkedList<>();

        Sender sender = new Sender(messageQueue);
        Printer printer1 = new Printer(messageQueue, "Printer 1");
        Printer printer2 = new Printer(messageQueue, "Printer 2");

        Thread senderThread = new Thread(sender);
        Thread printerThread1 = new Thread(printer1);
        Thread printerThread2 = new Thread(printer2);

        senderThread.start();
        printerThread1.start();
        printerThread2.start();

        senderThread.join();
        printerThread1.join();
        printerThread2.join();

        System.out.println("All messages printed!");
    }
}
