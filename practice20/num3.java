package practice20;

import java.io.Serializable;

public class num3 {

    static class Animal implements Serializable {
        protected String name;

        Animal(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "Животное: " + name;
        }
    }


    static class Triple<T extends Comparable<T>, V extends Animal & Serializable, K> {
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

        public T max(T other) {
            return first.compareTo(other) >= 0 ? first : other;
        }

        public void printInfo() {
            System.out.println("T (" + first.getClass().getSimpleName() + "): " + first);
            System.out.println("V (" + second.getClass().getSimpleName() + "): " + second);
            System.out.println("K (" + third.getClass().getSimpleName() + "): " + third);
        }
    }

    static class Cat extends Animal implements Serializable {
        Cat(String name) {
            super(name);
        }
    }

    public static void main(String[] args) {
        Triple<String, Cat, Integer> t = new Triple<>("сравнимая строка", new Cat("Барсик"), 100);

        t.printInfo();
        System.out.println("Максимум из строк: " + t.max("строка побольше"));
    }
}
