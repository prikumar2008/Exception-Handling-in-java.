//public class FinallyBlock {
//    public static void main(String[] args) {
//        try{
//        System.out.println(10/0);
//        }
//        //here the use of finally block is that--> when we don't solve exception and we want to print anything then we can use finally.
//        finally {
//        System.out.println("hello");
//        }
//    }
//}
    //now we are going to use of the finally block in method
    //Important for when we don't want to solve exception and want to print anything then we can use finally block like that.
public class FinallyBlock {
    public static void meth1()throws Exception {
        try {
            throw new Exception();
        }
        finally
        {
            System.out.println("hello");
        }
    }
        public static void main(String[] args)throws Exception
        {
            meth1();
        }
}

