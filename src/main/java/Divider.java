public class Divider {
    public double divide(double a, double b) {
        if (b==0) {
            System.out.println("Ошибка: деление на ноль");
            return 0;
        }
        else return a/b;
    }
}
