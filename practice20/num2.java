package practice20;

public class num2 {

    static class Triple<T, V, K> {
        private T first;
        private V second;
        private K third;

        public Triple(T first, V second, K third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public T getFirst()   { return first; }
        public V getSecond()  { return second; }
        public K getThird()   { return third; }

        public void printClassNames() {
            System.out.println("T: " + first.getClass().getName());
            System.out.println("V: " + second.getClass().getName());
            System.out.println("K: " + third.getClass().getName());
        }
    }

    public static void main(String[] args) {
        Triple<String, Integer, Double> t =
                new Triple<>("текст", 7, 2.5);

        t.printClassNames();
        System.out.println("Значения: " + t.getFirst() + ", " + t.getSecond() + ", " + t.getThird());
    }
}
