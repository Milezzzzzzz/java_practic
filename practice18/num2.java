package practice18;

import java.util.Scanner;

public class num2 {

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
            System.out.println("Программа завершила обработку.");
        }
    }

    public static void main(String[] args) {
        num2 example = new num2();
        example.exceptionDemo();
    }
}












