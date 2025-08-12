public class MultiThreadTextProcessor {
    public static void main(String[] args) throws InterruptedException {

    	TextInput textInput = new TextInput();
        String text = textInput.getTextFromUser();

        Thread emailThread = new Thread(new EmailExtracto(text));
        Thread phoneThread = new Thread(new PhoneExtractor(text));

        emailThread.start();
        phoneThread.start();

        emailThread.join();
        phoneThread.join();

        System.out.println("Processing finished!");
    }
}
