package alvitogamestore.classes;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexApp {
    public static void main(String[] args) {
        String text = "Hello, my name is Muhammad Alvito Madisyahputra. I'm 22 years old. I from Gunadarma University";

        Pattern pattern = Pattern.compile("[a-zA-Z]*[aA][a-zA-Z]*");

        Matcher matcher = pattern.matcher(text);

        while(matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
