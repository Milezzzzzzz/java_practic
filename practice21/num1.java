package practice21;

import java.util.ArrayList;
import java.util.List;

public class num1 {

    public static <T> List<T> convertArrayToList(T[] array) {
        List<T> list = new ArrayList<>();
        for (T element : array) {
            list.add(element);
        }
        return list;
    }

    public static void main(String[] args) {
        String[] strings = {"раз", "два", "три"};
        Integer[] numbers = {1, 2, 3, 4, 5};

        List<String> stringList = convertArrayToList(strings);
        List<Integer> numberList = convertArrayToList(numbers);

        System.out.println("Список строк: " + stringList);
        System.out.println("Список чисел: " + numberList);
    }
}
