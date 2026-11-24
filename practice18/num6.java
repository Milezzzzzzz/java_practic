package practice18;

public class num6 {

    public static class ThrowsDemo {
        public void printMessage(String key) {
            String message = getDetails(key);
            System.out.println(message);
        }

        public String getDetails(String key) {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            return "data for " + key;
        }
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();

        try {
            demo.printMessage("myKey");   // корректное значение
            demo.printMessage(null);      // null — исключение
            demo.printMessage("after");   // эта строка не выполнится
        } catch (NullPointerException e) {
            System.out.println("Caught in main: " + e.getMessage());
        }

        System.out.println("Program did not crash");
    }
}
