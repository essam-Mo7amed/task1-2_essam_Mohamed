import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailExtracto implements Runnable {
    private String text;

    public EmailExtracto(String text) {
        this.text = text;
    }

    @Override
    public void run() {
        Pattern emailPattern = Pattern.compile("[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}");
        Matcher matcher = emailPattern.matcher(text);
        System.out.println("Emails found:");
        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
