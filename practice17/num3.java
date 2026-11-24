package practice17;

import java.util.Scanner;

public class num3 {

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
        private Student root; // корневой узел

        void create() {
            root = null;
        }

        void add(Student s) {
            if (root == null) {
                root = s;
                s.next = s; // единственный элемент ссылается сам на себя
            } else {
                s.next = root.next;
                root.next = s;
                root = s; // новый элемент становится корневым
            }
        }

        boolean remove(String name) {
            if (root == null) return false;
            // особый случай: единственный элемент
            if (root.next == root && root.name.equals(name)) {
                root = null;
                return true;
            }
            Student prev = root;
            Student cur = root.next;
            do {
                if (cur.name.equals(name)) {
                    if (cur == root) root = prev; // удаляем корневой — корнем становится предыдущий
                    prev.next = cur.next;
                    return true;
                }
                prev = cur;
                cur = cur.next;
            } while (cur != root.next);
            return false;
        }

        Student find(String name) {
            if (root == null) return null;
            Student cur = root;
            do {
                if (cur.name.equals(name)) return cur;
                cur = cur.next;
            } while (cur != root);
            return null;
        }

        void printAll() {
            if (isEmpty()) {
                System.out.println("Список пуст.");
                return;
            }
            Student cur = root;
            do {
                cur.print();
                cur = cur.next;
            } while (cur != root);
        }

        void clear() {
            root = null;
        }

        boolean isEmpty() {
            return root == null;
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
