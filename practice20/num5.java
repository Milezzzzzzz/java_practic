package practice20;

public class num5 {

    static class Matrix<T extends Number> {
        private final int rows;
        private final int cols;
        private final T[][] data;

        @SuppressWarnings("unchecked")
        public Matrix(int rows, int cols) {
            this.rows = rows;
            this.cols = cols;
            this.data = (T[][]) new Number[rows][cols];
        }

        public void set(int row, int col, T value) {
            checkBounds(row, col);
            data[row][col] = value;
        }

        public T get(int row, int col) {
            checkBounds(row, col);
            return data[row][col];
        }

        private void checkBounds(int row, int col) {
            if (row < 0 || row >= rows || col < 0 || col >= cols) {
                throw new IndexOutOfBoundsException("Индекс [" + row + "][" + col + "] вне матрицы");
            }
        }

        public Matrix<Double> add(Matrix<?> other) {
            if (rows != other.rows || cols != other.cols) {
                throw new IllegalArgumentException("Размеры матриц не совпадают");
            }
            Matrix<Double> result = new Matrix<>(rows, cols);
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    result.set(i, j, data[i][j].doubleValue() + other.data[i][j].doubleValue());
                }
            }
            return result;
        }

        public Matrix<Double> multiply(Matrix<?> other) {
            if (cols != other.rows) {
                throw new IllegalArgumentException(
                        "Число столбцов первой матрицы должно равняться числу строк второй");
            }
            Matrix<Double> result = new Matrix<>(rows, other.cols);
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < other.cols; j++) {
                    double sum = 0;
                    for (int k = 0; k < cols; k++) {
                        sum += data[i][k].doubleValue() * other.data[k][j].doubleValue();
                    }
                    result.set(i, j, sum);
                }
            }
            return result;
        }

        public Matrix<Double> scale(double factor) {
            Matrix<Double> result = new Matrix<>(rows, cols);
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    result.set(i, j, data[i][j].doubleValue() * factor);
                }
            }
            return result;
        }

        public void print() {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.printf("%8.2f ", data[i][j].doubleValue());
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Matrix<Integer> a = new Matrix<>(2, 2);
        a.set(0, 0, 1); a.set(0, 1, 2);
        a.set(1, 0, 3); a.set(1, 1, 4);

        Matrix<Double> b = new Matrix<>(2, 2);
        b.set(0, 0, 5.0); b.set(0, 1, 6.0);
        b.set(1, 0, 7.0); b.set(1, 1, 8.0);

        System.out.println("Матрица A:");
        a.print();

        System.out.println("\nМатрица B:");
        b.print();

        System.out.println("\nA + B:");
        a.add(b).print();

        System.out.println("\nA * B:");
        a.multiply(b).print();

        System.out.println("\nA * 2.5:");
        a.scale(2.5).print();
    }
}
