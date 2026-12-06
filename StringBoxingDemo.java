public class StringBoxingDemo {
    public static void main(String[] args) {

        String s1 = "hello";
        String s2 = "Java Programming";

        System.out.println("String 1: " + s1);
        System.out.println("String 2: " + s2);

        System.out.println("Length: " + s2.length());
        System.out.println("Uppercase: " + s2.toUpperCase());
        System.out.println("Lowercase: " + s2.toLowerCase());

        System.out.println("Character at index 1: " + s1.charAt(1));

        System.out.println("Concatenation: " + s1.concat(" Java"));

        System.out.println("Substring: " + s2.substring(5));

        int a = 10;

        Integer obj = Integer.valueOf(a);

        System.out.println("Boxing: " + obj);

        Integer num = Integer.valueOf(20);

        int b = num.intValue();

        System.out.println("Unboxing: " + b);
    }
}