package practice18;


public class num6 {

    public void printMessage(String key) {

        try {
            String message = getDetails(key);
            System.out.println(message);

        } catch (NullPointerException e) {
            System.out.println("Ошибка при получении данных: "
                    + e.getMessage());
        }
    }

    public String getDetails(String key) {

        if (key == null) {
            throw new NullPointerException(
                    "null key in getDetails"
            );
        }

        return "data for " + key;
    }

    public static void main(String[] args) {

        num6 example = new num6();

        // Правильный ключ
        example.printMessage("Java");

        // Проверка обработки исключения
        example.printMessage(null);
    }
}
