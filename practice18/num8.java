package practice18;

import java.util.Scanner;

public class num8 {

    public static class ThrowsDemo {

        public void getKey() {
            Scanner myScanner = new Scanner(System.in);

            while (true) {
                System.out.print("Enter a key: ");
                String key = myScanner.next();
                try {
                    printDetails(key);
                    break; // всё хорошо — выходим из цикла
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage() + ". Try again.");
                }
            }
        }

        public void printDetails(String key) throws Exception {
            String message = getDetails(key);
            System.out.println(message);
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
        demo.getKey();
        System.out.println("Done");
    }
}
