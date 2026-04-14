//public class CheckedUnchecked {
//    public static void Fun1(){
//        try{
//            System.out.println(10/0);
//        }
//        catch(ArithmeticException e){
//
//            //we can use one of in three .
//            //imp. this is the use of exception classes's inbuilt methods and functions.
//
//            System.out.println(e.getMessage());

    /// /            System.out.println(e);
    /// /            e.printStackTrace();
//        }
//    }
//    public static void Fun2(){
//        Fun1();
//    }
//    public static void Fun3(){
//        Fun2();
//    }
//    public static void main(String[] args) {
//        Fun3();
//    }
//}


        //this is also a code for using class inbuilt function and make our own class and inherited from own class.
    class LowBalancedException extends Exception {
        public String toString() {
            return "Balanced should not be 5000";
        }
    }
public class CheckedUnchecked {

    public static void Fun1() {
        try
        {
            throw new LowBalancedException();
        }
        catch(LowBalancedException e)
        {
            System.out.println(e);
        }
    }public static void Fun2() {
        Fun1();
    }
    public static void Fun3() {
        Fun2();
    }
    public static void main(String[] args) {
        Fun3();
    }
}