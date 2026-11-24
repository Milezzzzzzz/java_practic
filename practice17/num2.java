package practice17;

import java.util.Scanner;

public class num2 {

    static class Student {
        String name;
        int age;
        Student prev, next;

        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        void read(Scanner sc) {
            System.out.print("Введите имя: ");
            name = sc.nextLine();
            System.out.print("Введите возраст: ");
            age = Integer.parseInt(sc.nextLine());
        }

        void print() {
            System.out.println("Студент: " + name + ", возраст: " + age);
        }
    }

    static class StudentList {
        private Student begin, end;

        void create() {
            begin = null;
            end = null;
        }

        void add(Student s) {
            if (begin == null) {
                begin = s;
                end = s;
            } else {
                s.prev = end;
                end.next = s;
                end = s;
            }
        }

        boolean remove(String name) {
            Student cur = begin;
            while (cur != null) {
                if (cur.name.equals(name)) {
                    if (cur.prev != null) cur.prev.next = cur.next;
                    else begin = cur.next;
                    if (cur.next != null) cur.next.prev = cur.prev;
                    else end = cur.prev;
                    return true;
                }
                cur = cur.next;
            }
            return false;
        }

        Student find(String name) {
            Student cur = begin;
            while (cur != null) {
                if (cur.name.equals(name)) return cur;
                cur = cur.next;
            }
            return null;
        }

        void printAll() {
            if (isEmpty()) {
                System.out.println("Список пуст.");
                return;
            }
            for (Student cur = begin; cur != null; cur = cur.next) cur.print();
        }

        void clear() {
            begin = null;
            end = null;
        }

        boolean isEmpty() {
            return begin == null;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentList list = new StudentList();
        list.create();

        while (true) {
            System.out.println("\n1-добавить  2-удалить  3-найти  4-вывести  5-очистить  6-пуст?  0-выход");
            System.out.print("Выбор: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    Student s = new Student("", 0);
                    s.read(sc);
                    list.add(s);
                    break;
                case "2":
                    System.out.print("Имя для удаления: ");
                    System.out.println(list.remove(sc.nextLine()) ? "Удалено." : "Не найдено.");
                    break;
                case "3":
                    System.out.print("Имя для поиска: ");
                    Student f = list.find(sc.nextLine());
                    if (f != null) f.print(); else System.out.println("Не найдено.");
                    break;
                case "4":
                    list.printAll();
                    break;
                case "5":
                    list.clear();
                    System.out.println("Список очищен.");
                    break;
                case "6":
                    System.out.println(list.isEmpty() ? "Список пуст." : "В списке есть элементы.");
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Нет такой команды.");
            }
        }
    }
}
