public class Main {
    public static void main(String[] args) {
        System.out.println("hello world!");

        // Лабораторная работа №2
        System.out.println("\nЛабораторная №2");
        task1(2.5);
        task2(1.8);
        task3(3.2);
        task4(0.5);
        task5(2.0);
        task6(1.5);

        // Лабораторная работа №3
        System.out.println("\nЛабораторная №3");
        task7(2.0, 1.0);
        task8(3.0, 2.0);
        task9(4.0, 2.0);
        task10(5, 3);
        task11(2.5, 1.5);
        task12(4, 2);
    }

    public static void task1(double x) {
        double y = Math.pow(x, 3) + 2.5 * Math.pow(x, 2) - x + 1;
        System.out.printf("1. y = x³ + 2.5x² - x + 1, при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task2(double x) {
        double y = Math.sqrt(Math.pow(x, 2) + 1) + Math.abs(x);
        System.out.printf("2. y = √(x² + 1) + |x|, при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task3(double x) {
        double y = Math.log(Math.abs(x)) + Math.sin(x);
        System.out.printf("3. y = ln|x| + sin(x), при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task4(double x) {
        double y = Math.exp(x) + Math.cos(x);
        System.out.printf("4. y = e^x + cos(x), при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task5(double x) {
        double y = (Math.pow(x, 2) - 1) / (Math.pow(x, 2) + 1);
        System.out.printf("5. y = (x² - 1)/(x² + 1), при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task6(double x) {
        double y = Math.tan(x) + 2 * x;
        System.out.printf("6. y = tg(x) + 2x, при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task7(double a, double b) {
        double max = (a > b) ? a : b;
        double min = (a < b) ? a : b;
        double y = max + min;
        System.out.printf("1. y = max(%.1f,%.1f) + min(%.1f,%.1f) = %.1f%n", a, b, a, b, y);
    }

    public static void task8(double a, double b) {
        double y = Math.pow(a + b, 2) - Math.pow(a - b, 2);
        System.out.printf("2. y = (%.1f+%.1f)² - (%.1f-%.1f)² = %.1f%n", a, b, a, b, y);
    }

    public static void task9(double a, double b) {
        double y = (Math.abs(a) + Math.abs(b)) / 2;
        System.out.printf("3. y = (|%.1f| + |%.1f|) / 2 = %.1f%n", a, b, y);
    }

    public static void task10(int a, int b) {
        int y = a % b + b % a;
        System.out.printf("4. y = %d %% %d + %d %% %d = %d%n", a, b, b, a, y);
    }

    public static void task11(double a, double b) {
        double y = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        System.out.printf("5. y = √(%.1f² + %.1f²) = %.4f%n", a, b, y);
    }

    public static void task12(int a, int b) {
        int y = (a + b) * (a % 2 + b % 2);
        System.out.printf("6. y = (%d + %d) * (%d %% 2 + %d %% 2) = %d%n", a, b, a, b, y);
    }
}