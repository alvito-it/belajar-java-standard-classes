package alvitogamestore.classes;

public class NumberApp {
    public static void main(String[] args) {
        Integer intValue = 10;

        Long longValue = intValue.longValue();
        System.out.println(longValue);

        Double doubleValue = longValue.doubleValue();
        System.out.println(doubleValue);

        Short shortValue = doubleValue.shortValue();
        System.out.println(shortValue);

        String example = "10000";

        Integer conversionExample = Integer.valueOf(example);
        System.out.println(conversionExample instanceof Integer);
        System.out.println(conversionExample);

        example = "1000.10";

        Double conversionExample2 = Double.valueOf(example);
        System.out.println(conversionExample2);

        example = "Alvito";
        Short conversionExample3 = Short.valueOf(example);
//        System.out.println(conversionExample3); // ERROR
    }
}
