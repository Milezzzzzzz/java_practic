package practice18;

import java.util.Scanner;

public class num3 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");

            String intString = myScanner.next();

            int i = Integer.parseInt(intString);

            System.out.println(2 / i);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: неправильный формат числа.");

        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль.");

        } catch (Exception e) {
            // Общий обработчик должен находиться последним.
            System.out.println("Произошла другая ошибка: " + e);
        }
    }

    public static void main(String[] args) {
        num3 example = new num3();
        example.exceptionDemo();
    }
}
