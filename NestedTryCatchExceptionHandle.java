public class NestedTryCatchExceptionHandle {
    public static void main(String[] args) {
//        try{
//            int [] a = {30,20,10,5,0};
//            double c = a[0]/a[3];
//            System.out.println(c+" ");
//            System.out.println(a[4]);
//        }
//        catch(ArithmeticException e){
//            System.out.println("Denominator should not be zero.");
//        }
//        catch(ArrayIndexOutOfBoundsException e){
//            System.out.println("Array index out of bounds.");
//        }
//        System.out.println("jai shree ram");


        //is code me ak problem hai jab uper wala try block me first query sahi hogi tab hi niche wale dono catch block chalenge nahi to nahi chalenge
        try{
            int[] a = {30,20,10,5,0};
            int c = a[1]/a[3];
            System.out.println(c+" ");

            try{
                System.out.println(a[5]+" ");
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("that value is not in array");
            }

        }
        catch(ArithmeticException e){
            System.out.println("denominator can't be zero");
        }
        System.out.println("jai shree ram");
    }
}
