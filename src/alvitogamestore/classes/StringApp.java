package alvitogamestore.classes;

public class StringApp {
    public static void main(String[] args) {
        String name = "Muhammad Alvito Madisyahputra";
        String nameLowercase = name.toLowerCase();
        String nameUppercase = name.toUpperCase();

        System.out.println(name);
        System.out.println(nameLowercase);
        System.out.println(nameUppercase);
        System.out.println(name.length());
        System.out.println(name.startsWith("Muhammad"));
        System.out.println(name.endsWith("Madisyahputra"));

        String[] names = name.split(" ");

        for(String value : names) {
            System.out.println(value);
        }

        System.out.println("  ".isBlank());
        System.out.println("  ".isEmpty());
        System.out.println("".isEmpty());
        System.out.println(name.substring(0, 8));
        System.out.println(name.substring(9, 15));
        System.out.println(name.charAt(9));
    }
}
