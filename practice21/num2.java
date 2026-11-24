package practice21;

import java.util.Arrays;

public class num2 {

    // Класс умеет хранить массив элементов любого типа
    static class AnyTypeArray<T> {
        private Object[] data;
        private int size = 0;

        public AnyTypeArray(int initialCapacity) {
            data = new Object[initialCapacity];
        }

        public void add(T value) {
            if (size == data.length) { // рост массива при переполнении
                data = Arrays.copyOf(data, data.length * 2);
            }
            data[size++] = value;
        }

        @SuppressWarnings("unchecked")
        public T get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Индекс " + index + " вне границ");
            }
            return (T) data[index];
        }

        public int size() {
            return size;
        }
    }

    public static void main(String[] args) {
        AnyTypeArray<Integer> ints = new AnyTypeArray<>(2);
        ints.add(1);
        ints.add(2);
        ints.add(3); // здесь массив вырастет с 2 до 4 элементов

        AnyTypeArray<String> strs = new AnyTypeArray<>(2);
        strs.add("А");
        strs.add("Б");
        strs.add("В");

        System.out.println("Числа: " + ints.get(0) + ", " + ints.get(1) + ", " + ints.get(2));
        System.out.println("Строки: " + strs.get(0) + ", " + strs.get(1) + ", " + strs.get(2));
        System.out.println("Размеры: " + ints.size() + " и " + strs.size());
    }
}
