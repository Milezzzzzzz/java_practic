package practice18;

public class num1 {

    public static class Exception1 {
        public void exceptionDemo() {
            System.out.println(2 / 0);
        }
    }

    public static void main(String[] args) {
        Exception1 e = new Exception1();
        e.exceptionDemo();
    }
}

/*
package practice18;

public class num1 {

    public static class Exception1 {
        public void exceptionDemo() {
            try {
                System.out.println(2 / 0);
            } catch (ArithmeticException e) {
                System.out.println("Attempted division by zero");
            }
        }
    }

    public static void main(String[] args) {
        Exception1 e = new Exception1();
        e.exceptionDemo();
    }
}
*/
