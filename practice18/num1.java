package practice18;


public class num1 {

    public void exceptionDemo() {

        // Вариант 1: целочисленное деление на ноль
        // System.out.println(2 / 0);
        // ОШИБКА ВО ВРЕМЯ ВЫПОЛНЕНИЯ:
        // ArithmeticException: / by zero

        // Вариант 2: деление вещественных чисел
        System.out.println(2.0 / 0.0);
        // Результат: Infinity
        // Для double деление на ноль не вызывает ArithmeticException.

        // Вариант 3: правильная обработка исключения
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }

    public static void main(String[] args) {
        num1 example = new num1();
        example.exceptionDemo();
    }
}
