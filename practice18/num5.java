package practice18;

public class num5 {

    public static class ThrowsDemo {
        public void getDetails(String key) {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            System.out.println("data for " + key);
        }
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        demo.getDetails(null);
    }
}

/*
package practice18;

public class num5 {

    public static class ThrowsDemo {
        public void getDetails(String key) {
            try {
                if (key == null) {
                    throw new NullPointerException("null key in getDetails");
                }
                System.out.println("data for " + key);
            } catch (NullPointerException e) {
                System.out.println("Caught inside getDetails: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        demo.getDetails(null);
        System.out.println("Program continues normally");
    }
}
*/
