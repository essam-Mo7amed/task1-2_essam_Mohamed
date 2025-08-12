import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PhoneExtractor implements Runnable {
    private String text;

    public PhoneExtractor(String text) {
        this.text = text;
    }

    @Override
    public void run() {
        Pattern phonePattern = Pattern.compile("(\\(\\d{3}\\)\\s*|\\d{3}[-\\s])\\d{3}[-\\s]\\d{4}");
        Matcher matcher = phonePattern.matcher(text);
        System.out.println("Phone numbers found:");
        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
