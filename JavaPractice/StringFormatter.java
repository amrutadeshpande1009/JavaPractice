
public class StringFormatter {
    public static void main(String[] args) {
        Formatter formatter = str -> str.chars()
                                        .mapToObj(c -> String.valueOf((char) c))
                                        .reduce((a, b) -> a + " " + b)
                                        .orElse("");
        System.out.println("Formatted: " + formatter.format("CG"));
    }

    @FunctionalInterface
    interface Formatter {
        String format(String input);
    }
}
