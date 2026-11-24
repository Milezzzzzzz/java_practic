package practice17;

import java.util.Scanner;

public class num1 {

    static class Student {
        String name;
        int age;
        Student next;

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
        private Student head;

        void create() {
            head = null;
        }

        void add(Student s) {
            if (head == null) {
                head = s;
            } else {
                Student cur = head;
                while (cur.next != null) cur = cur.next;
                cur.next = s;
            }
        }

        boolean remove(String name) {
            if (head == null) return false;
            if (head.name.equals(name)) {
                head = head.next;
                return true;
            }
            Student cur = head;
            while (cur.next != null) {
                if (cur.next.name.equals(name)) {
                    cur.next = cur.next.next;
                    return true;
                }
                cur = cur.next;
            }
            return false;
        }

        Student find(String name) {
            Student cur = head;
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
            Student cur = head;
            while (cur != null) {
                cur.print();
                cur = cur.next;
            }
        }

        void clear() {
            head = null;
        }

        boolean isEmpty() {
            return head == null;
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

