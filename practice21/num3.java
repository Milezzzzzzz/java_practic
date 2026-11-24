package practice21;

public class num3 {

    public static <T> T getElement(T[] array, int index) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException(
                    "Индекс " + index + " вне границ массива (длина: " + array.length + ")");
        }
        return array[index];
    }

    public static void main(String[] args) {
        String[] words = {"красный", "зелёный", "синий"};
        Double[] doubles = {1.5, 2.5, 3.5};

        System.out.println(getElement(words, 1));   // зелёный
        System.out.println(getElement(doubles, 0)); // 1.5

        try {
            System.out.println(getElement(words, 5));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
