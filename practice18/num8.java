package practice18;

import java.util.Scanner;

public class num8 {

    public void getKey() {

        Scanner myScanner = new Scanner(System.in);

        boolean correctKey = false;

        while (!correctKey) {

            try {
                System.out.print("Введите ключ: ");

                String key = myScanner.nextLine();

                printDetails(key);

                // Если ошибок не возникло,
                // завершаем цикл.
                correctKey = true;

            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.println("Попробуйте ещё раз.");
            }
        }
    }

    public void printDetails(String key) throws Exception {

        String message = getDetails(key);

        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {

        if (key.trim().isEmpty()) {
            throw new Exception("Key set to empty string");
        }

        return "data for " + key;
    }

    public static void main(String[] args) {

        num8 example = new num8();

        example.getKey();
    }
}
