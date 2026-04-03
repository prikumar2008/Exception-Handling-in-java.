public class IndexedOutOfBound {
    public static void main(String[] args) {
        try{
            int [] x = {10, 20, 30, 40, 50 };
            System.out.print(x[5]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("that value is not in array");
        }
    }
}
