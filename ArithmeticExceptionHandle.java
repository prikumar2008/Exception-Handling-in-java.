import java.util.Scanner;

public class ExceptionHandle {
    public static void main(String[] args) {
        try {
            //it will be execute only when b!=0
            Scanner sc = new Scanner(System.in);
            System.out.print("a: ");
            int a = sc.nextInt();
            System.out.print("b: ");
            int b = sc.nextInt();
            int c = a / b;
            System.out.println(c);
        }
        //it will be execute when b=0
        catch (ArithmeticException e) {
            System.out.println("Denominator should not be zero.");
        }
        System.out.print("Happy coding ");
    }
}
