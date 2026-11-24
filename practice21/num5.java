package practice21;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class num5 {

    static class Solution<T, V, K> {
        private T first;
        private V second;
        private K third;

        public Solution(T first, V second, K third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public T getFirst()   { return first; }
        public V getSecond()  { return second; }
        public K getThird()   { return third; }

        public ArrayList<T> newArrayList(T... elements) {
            ArrayList<T> list = new ArrayList<>();
            for (T e : elements) {
                list.add(e);
            }
            return list;
        }

        public HashSet<T> newHashSet(T... elements) {
            HashSet<T> set = new HashSet<>();
            for (T e : elements) {
                set.add(e);
            }
            return set;
        }

        public HashMap<K, V> newHashMap(K[] keys, V[] values) {
            HashMap<K, V> map = new HashMap<>();
            int n = Math.min(keys.length, values.length);
            for (int i = 0; i < n; i++) {
                map.put(keys[i], values[i]);
            }
            return map;
        }
    }

    public static void main(String[] args) {
        Solution<String, Integer, Character> solution =
                new Solution<>("строка", 42, 'X');

        System.out.println("Поля класса: " + solution.getFirst() + ", "
                + solution.getSecond() + ", " + solution.getThird());

        ArrayList<String> list = solution.newArrayList("один", "два", "три");
        System.out.println("newArrayList: " + list);

        HashSet<Integer> set = solution.newHashSet(1, 2, 3, 2, 1);
        System.out.println("newHashSet: " + set);

        Integer[] keys = {1, 2, 3};
        String[] values = {"январь", "февраль", "март"};
        HashMap<Integer, String> map = solution.newHashMap(keys, values);
        System.out.println("newHashMap: " + map);
    }
}
