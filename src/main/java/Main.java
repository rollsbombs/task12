import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            scanner.useLocale(Locale.US);
            Multiplier multiplier = new Multiplier();
            Divider divider = new Divider();
            Adder adder = new Adder();
            Subtractor subtractor = new Subtractor();
            System.out.println("Введите число a");
            double a = scanner.nextDouble();
            System.out.println("Введите число b");
            double b = scanner.nextDouble();
            System.out.println("Результат умножения a и b: " + multiplier.multiply(a, b));
            System.out.println("Результат деления a и b: " + divider.divide(a, b));
            System.out.println("Результат сложения a и b: " + adder.add(a, b));
            System.out.println("Результат вычитания a и b: " + subtractor.subtract(a, b));
        }
    }
}
