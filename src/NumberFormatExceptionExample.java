public class NumberFormatExceptionExample {
    public static void main(String[] args) {
        try {
            int number = Integer.parseInt("Java");
            System.out.println(number);
        } catch (NumberFormatException e) {
            System.out.println("Input is not a valid integer.");
        }
    }
}
