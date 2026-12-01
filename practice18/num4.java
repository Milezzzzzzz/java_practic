package practice18;

import java.util.Scanner;

public class num4 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");

            String intString = myScanner.next();

            int i = Integer.parseInt(intString);

            System.out.println(2 / i);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не целое число.");

        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль.");

        } finally {
            System.out.println("Блок finally выполнен.");
        }
    }

    public static void main(String[] args) {
        num4 example = new num4();
        example.exceptionDemo();
    }
}
