package practice18;

import java.util.Scanner;

public class num7 {

    public void getKey() {
        Scanner myScanner = new Scanner(System.in);

        try {
            System.out.print("Введите ключ: ");
            String key = myScanner.nextLine();

            printDetails(key);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void printDetails(String key) throws Exception {

        try {
            String message = getDetails(key);
            System.out.println(message);

        } catch (Exception e) {

            // Исключение передаётся выше по цепочке вызовов.
            throw e;
        }
    }

    private String getDetails(String key) throws Exception {

        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }

        return "data for " + key;
    }

    public static void main(String[] args) {
        num7 example = new num7();
        example.getKey();
    }
}
