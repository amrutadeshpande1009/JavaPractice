
public class FactorialCalculator {
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Factorial fact = FactorialCalculator::factorial;
        System.out.println("Factorial of 5: " + fact.compute(5));
    }

    @FunctionalInterface
    interface Factorial {
        int compute(int n);
    }
}
