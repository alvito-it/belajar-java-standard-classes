package alvitogamestore.classes;

public class StringBuilderApp {
    public static void main(String[] args) {
//        String name = "Alvito";
//        name = "Muhammad" + " " + name;
//        name = name + " " + "Madisyahputra";
//        System.out.println(name);

        // In memory (String is immutable)
        // 1. Alvito
        // 2. Muhammad Alvito
        // 3. Muhammad Alvito Madisyahputra

        StringBuilder name = new StringBuilder();
        name.append("Muhammad");
        name.append(" ");
        name.append("Alvito");
        name.append(" ");
        name.append("Madisyahputra");

        String mergeName = name.toString();
        System.out.println(mergeName);
    }
}
