package practice18;


public class num5 {

    public void getDetails(String key) {

        if (key == null) {

            // ОШИБКА:
            // throw newNullPointerException("Сообщение");

            // ПРАВИЛЬНО:
            throw new NullPointerException(
                    "null key in getDetails"
            );
        }

        System.out.println("Ключ: " + key);
    }

    public static void main(String[] args) {

        num5 example = new num5();

        try {
            example.getDetails(null);

        } catch (NullPointerException e) {
            System.out.println("Перехвачено исключение: "
                    + e.getMessage());
        }
    }
}
