public class Verification {
    public static void main(String[] args) {
        FineCalculator calculator = new FineCalculator();
        check(calculator.calculateFine(3), 0.0, "3 days");
        check(calculator.calculateFine(5), 0.0, "5 days");
        check(calculator.calculateFine(6), 0.5, "6 days");
        check(calculator.calculateFine(10), 2.5, "10 days");
        check(calculator.calculateFine(50), 20.0, "50 days");
        System.out.println("All 5 manual verification checks passed.");
    }
    private static void check(double actual, double expected, String testName) {
        if (Math.abs(actual - expected) > 0.000001) {
            throw new AssertionError(testName + " failed: expected " + expected + ", got " + actual);
        }
        System.out.println("PASS: " + testName);
    }
}
