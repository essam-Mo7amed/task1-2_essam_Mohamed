import java.util.Scanner;

public class TextInput {
    public String getTextFromUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your text (press Enter then Ctrl+Z or Ctrl+D to finish):");
        String text = scanner.useDelimiter("\\A").next(); 
        scanner.close();
        return text;
    }
}
