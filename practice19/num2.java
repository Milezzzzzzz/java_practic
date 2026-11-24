package practice19;

import java.util.Scanner;

public class num2 {

    // ---------- Исключения ----------

    static class EmptyStringException extends Exception {
        EmptyStringException(String message) {
            super(message);
        }
    }

    static class StudentNotFoundException extends Exception {
        StudentNotFoundException(String message) {
            super(message);
        }
    }

    // ---------- Student ----------

    static class Student {
        private String name;
        private double gpa;

        Student(String name, double gpa) {
            this.name = name;
            this.gpa = gpa;
        }

        String getName() { return name; }
        double getGpa()  { return gpa; }

        void print() {
            System.out.printf("Студент: %-15s Средний балл: %.2f%n", name, gpa);
        }
    }

    // ---------- LabClass ----------

    static class LabClass {
        private Student[] students;  // массив ссылок на объекты
        private int count;

        LabClass() {
            students = new Student[10];
            count = 0;
        }

        void addStudent(Student s) {
            if (count == students.length) {              // расширяем массив
                Student[] bigger = new Student[students.length * 2];
                for (int i = 0; i < count; i++) bigger[i] = students[i];
                students = bigger;
            }
            students[count++] = s;
        }

        int size() { return count; }

        Student find(String name) throws StudentNotFoundException, EmptyStringException {
            if (name == null || name.trim().isEmpty()) {
                throw new EmptyStringException("ФИО для поиска не может быть пустой строкой");
            }
            for (int i = 0; i < count; i++) {
                if (students[i].getName().equalsIgnoreCase(name.trim())) {
                    return students[i];
                }
            }
            throw new StudentNotFoundException(
                    "Студент \"" + name + "\" не найден в картотеке");
        }

        // Сортировка слиянием по убыванию среднего балла
        void sortByGpa() {
            if (count > 1) {
                mergeSort(students, new Student[count], 0, count - 1);
            }
        }

        private void mergeSort(Student[] arr, Student[] temp, int left, int right) {
            if (left >= right) return;
            int mid = (left + right) / 2;
            mergeSort(arr, temp, left, mid);
            mergeSort(arr, temp, mid + 1, right);
            merge(arr, temp, left, mid, right);
        }

        private void merge(Student[] arr, Student[] temp, int left, int mid, int right) {
            int i = left, j = mid + 1, k = left;
            while (i <= mid && j <= right) {
                if (arr[i].getGpa() >= arr[j].getGpa()) temp[k++] = arr[i++];
                else                                    temp[k++] = arr[j++];
            }
            while (i <= mid)   temp[k++] = arr[i++];
            while (j <= right) temp[k++] = arr[j++];
            for (int t = left; t <= right; t++) arr[t] = temp[t];
        }

        void printAll() {
            if (count == 0) {
                System.out.println("Картотека пуста.");
                return;
            }
            for (int i = 0; i < count; i++) students[i].print();
        }
    }

    // ---------- LabClassUI (пользовательский интерфейс) ----------

    static class LabClassUI {
        private final LabClass labClass = new LabClass();
        private final Scanner sc = new Scanner(System.in);

        void run() {
            while (true) {
                System.out.println("\n1-добавить студента  2-найти по ФИО  "
                        + "3-отсортировать по баллу  4-вывести всех  0-выход");
                System.out.print("Выбор: ");
                String choice = sc.nextLine().trim();

                try {
                    switch (choice) {
                        case "1":
                            Student s = readStudent();
                            labClass.addStudent(s);
                            System.out.println("Студент добавлен.");
                            break;
                        case "2":
                            System.out.print("Введите ФИО: ");
                            labClass.find(sc.nextLine()).print();
                            break;
                        case "3":
                            labClass.sortByGpa();
                            System.out.println("Список отсортирован по среднему баллу.");
                            break;
                        case "4":
                            labClass.printAll();
                            break;
                        case "0":
                            return;
                        default:
                            System.out.println("Нет такой команды.");
                    }
                } catch (EmptyStringException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                } catch (StudentNotFoundException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }

        private Student readStudent() throws EmptyStringException {
            System.out.print("Введите ФИО: ");
            String name = sc.nextLine();
            if (name.trim().isEmpty()) {
                throw new EmptyStringException("ФИО студента не может быть пустой строкой");
            }
            System.out.print("Введите средний балл: ");
            double gpa = Double.parseDouble(sc.nextLine());
            return new Student(name.trim(), gpa);
        }
    }

    // ---------- LabClassDriver ----------

    static class LabClassDriver {
        public static void main(String[] args) {
            LabClassUI ui = new LabClassUI();
            ui.run();
        }
    }
}
