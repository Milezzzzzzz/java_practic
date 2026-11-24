package practice9PART3;

public class num3 {

    static class Student {
        String name;
        int id;
        double gpa;

        Student(String name, int id, double gpa) {
            this.name = name;
            this.id = id;
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return String.format("Студент: %-10s ID: %-4d GPA: %.2f", name, id, gpa);
        }
    }

    private static void merge(Student[] arr, Student[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;

        while (i <= mid && j <= right) {
            if (arr[i].id <= arr[j].id) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid)  temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        for (int t = left; t <= right; t++) {
            arr[t] = temp[t];
        }
    }

    private static void mergeSort(Student[] arr, Student[] temp, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSort(arr, temp, left, mid);
        mergeSort(arr, temp, mid + 1, right);
        merge(arr, temp, left, mid, right);
    }

    public static void main(String[] args) {
        Student[] list1 = {
                new Student("Аня",     3, 4.5),
                new Student("Борис",   1, 3.8),
                new Student("Вера",    5, 4.9),
                new Student("Глеб",    2, 3.2)
        };

        Student[] list2 = {
                new Student("Дина",    6, 4.1),
                new Student("Егор",    4, 3.5),
                new Student("Жанна",   8, 4.7),
                new Student("Захар",   7, 3.9)
        };

        // Объединяем два списка в один
        Student[] merged = new Student[list1.length + list2.length];
        int pos = 0;
        for (Student s : list1) merged[pos++] = s;
        for (Student s : list2) merged[pos++] = s;

        System.out.println("Списки до сортировки:");
        for (Student s : merged) System.out.println(s);

        mergeSort(merged, new Student[merged.length], 0, merged.length - 1);

        System.out.println("\nОбъединённый отсортированный список (по ID):");
        for (Student s : merged) System.out.println(s);
    }
}
