package alvitogamestore.classes;

import java.util.StringTokenizer;

public class StringTokenizerApp {
    public static void main(String[] args) {
        String name = "Muhammad Alvito Madisyahputra";

        StringTokenizer tokenizer = new StringTokenizer(name, " ");

        while(tokenizer.hasMoreElements()) {
            String result = tokenizer.nextToken();
            System.out.println(result);
        }
    }
}
