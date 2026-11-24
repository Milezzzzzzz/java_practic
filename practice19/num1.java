package practice19;

import java.util.Scanner;

public class num1 {

    // Собственное исключение для недействительного ИНН
    static class InvalidINNException extends Exception {
        InvalidINNException(String message) {
            super(message);
        }
    }

    static class Order {
        private String fullName;
        private String inn;

        // ИНН физического лица — 12 цифр
        private static boolean isValidINN(String inn) {
            if (inn == null || inn.length() != 12) return false;
            for (char c : inn.toCharArray()) {
                if (!Character.isDigit(c)) return false;
            }
            return true;
        }

        void readFromConsole(Scanner sc) throws InvalidINNException {
            System.out.print("Введите ФИО: ");
            fullName = sc.nextLine();

            System.out.print("Введите ИНН: ");
            inn = sc.nextLine();

            if (!isValidINN(inn)) {
                throw new InvalidINNException(
                        "ИНН \"" + inn + "\" недействителен: требуется ровно 12 цифр");
            }
        }

        void print() {
            System.out.println("Заказ оформлен. Клиент: " + fullName + ", ИНН: " + inn);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Order order = new Order();

        boolean success = false;
        while (!success) {
            try {
                order.readFromConsole(sc);
                success = true;
            } catch (InvalidINNException e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.println("Попробуйте ещё раз.\n");
            }
        }
        order.print();
    }
}
