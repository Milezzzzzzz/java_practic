package practice20;

public class num1 {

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

        public void setFirst(T first)    { this.first = first; }
        public void setSecond(V second)  { this.second = second; }
        public void setThird(K third)    { this.third = third; }
    }

    public static void main(String[] args) {
        Triple<String, Integer, Double> t =
                new Triple<>("пример", 42, 3.14);

        System.out.println(t.getFirst() + ", " + t.getSecond() + ", " + t.getThird());
    }
}
