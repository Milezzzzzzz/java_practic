package practice18;

import java.util.Scanner;

public class num7 {

    public static class ThrowsDemo {

        public void getKey() throws Exception {
            Scanner myScanner = new Scanner(System.in);
            System.out.print("Enter a key: ");
            String key = myScanner.next();
            printDetails(key);
        }

        public void printDetails(String key) {
            try {
                String message = getDetails(key);
                System.out.println(message);
            } catch (Exception e) {
                throw e; // здесь была ошибка компиляции, пока не добавили throws
            }
        }

        private String getDetails(String key) throws Exception {
            if (key.equals("")) {
                throw new Exception("Key set to empty string");
            }
            return "data for " + key;
        }
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        try {
            demo.getKey();
        } catch (Exception e) {
            System.out.println("Caught in main: " + e.getMessage());
        }
    }
}
