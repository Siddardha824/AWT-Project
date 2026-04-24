public class ExceptionHandling {

    public static void checkAge(int age) throws ArithmeticException {
        if(age < 18) {
            throw new ArithmeticException("Access denined");
        }
        else {
            System.out.println("Access granted");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(20);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Program Finished");
    }
}