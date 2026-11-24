package practice20;

public class num4 {

    static class MinMax<T extends Comparable<T>> {
        private final T[] array;

        @SuppressWarnings("unchecked")
        public MinMax(T[] array) {
            this.array = array;
        }

        public T min() {
            if (array.length == 0) throw new IllegalArgumentException("Массив пуст");
            T min = array[0];
            for (T item : array) {
                if (item.compareTo(min) < 0) min = item;
            }
            return min;
        }

        public T max() {
            if (array.length == 0) throw new IllegalArgumentException("Массив пуст");
            T max = array[0];
            for (T item : array) {
                if (item.compareTo(max) > 0) max = item;
            }
            return max;
        }

        public void print() {
            System.out.println("Массив: " + java.util.Arrays.toString(array));
            System.out.println("min = " + min() + ", max = " + max());
        }
    }

    static class Calculator {
        public static <N extends Number> double sum(N a, N b) {
            return a.doubleValue() + b.doubleValue();
        }

        public static <N extends Number> double multiply(N a, N b) {
            return a.doubleValue() * b.doubleValue();
        }

        public static <N extends Number> double divide(N a, N b) {
            if (b.doubleValue() == 0) {
                throw new ArithmeticException("Деление на ноль");
            }
            return a.doubleValue() / b.doubleValue();
        }

        public static <N extends Number> double subtraction(N a, N b) {
            return a.doubleValue() - b.doubleValue();
        }
    }

    public static void main(String[] args) {
        Integer[] ints = {5, 2, 9, 1, 7};
        String[] strs = {"кот", "абрикос", "жираф"};

        MinMax<Integer> m1 = new MinMax<>(ints);
        m1.print();

        MinMax<String> m2 = new MinMax<>(strs);
        m2.print(); // строки сравниваются лексикографически

        System.out.println();
        System.out.println("sum(2, 3.5) = " + Calculator.sum(2, 3.5));
        System.out.println("multiply(4, 2) = " + Calculator.multiply(4, 2));
        System.out.println("divide(10, 4) = " + Calculator.divide(10, 4));
        System.out.println("subtraction(7.5, 3) = " + Calculator.subtraction(7.5, 3));
    }
}
