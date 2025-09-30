package alvitogamestore.classes;

import java.util.StringJoiner;

public class StringJoinerApp {
    public static void main(String[] args) {
        StringJoiner joiner = new StringJoiner(", ", "[", "]");

        joiner.add("Muhammad");
        joiner.add("Alvito");
        joiner.add("Madisyahputra");

        String names = joiner.toString();
        System.out.println(names);
    }
}
