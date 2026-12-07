public class Main {
    public static void main(String[] args) {
        FineCalculator calculator = new FineCalculator();
        System.out.println("Fine for 3 days: " + calculator.calculateFine(3));
        System.out.println("Fine for 5 days: " + calculator.calculateFine(5));
        System.out.println("Fine for 6 days: " + calculator.calculateFine(6));
        System.out.println("Fine for 10 days: " + calculator.calculateFine(10));
        System.out.println("Fine for 50 days: " + calculator.calculateFine(50));
    }
}
