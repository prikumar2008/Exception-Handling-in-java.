//public class ThrowThrows {
//    public static int meth1(){
//        return 10/0;                        // this is showing exception so we will handle with the help of try catch and we can use it in any function
//    }
//    public static void meth2(){
//        meth1();
//    }
//    public static void meth3(){
//        meth2();
//    }
//    public static void main(String[] args) {
//        try{
//        meth3();
//        }
//        catch(Exception e){
//            System.out.println(e);
//        }
//    }


    //handle with help of throw and throws:
    //now we will  actually use throw and throws.
public class ThrowThrows {

    public static int area(int l , int b)throws ArithmeticException     //method #1
    {
        if(l<0 || b<0)                                                  //condition
            throw new ArithmeticException("l and b should not be negative");    //throw statement

        return l*b;
    }
    static void meth1()throws ArithmeticException{                  //throws jab tak likhna padega jab tak ki try catch na mil jaye.
        area(-10 , 5);
    }
    public static void main(String[] args)throws ArithmeticException{
        try{
        meth1();
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
    }
}
