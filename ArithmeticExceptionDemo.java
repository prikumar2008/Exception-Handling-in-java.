import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("a: ");
        int a = input.nextInt();    //when the value of a is anything.
        System.out.println("b: ");
        int b = input.nextInt();    // the value of b is 0
        int c = a/b;
        System.out.println("c: " + c); //Exception getting
        // code will be crash after getting the values of a and b
        //and it will not work further.
        System.out.println("Hello everyone ");

    }
}
