public class iseven {
    public static boolean isEven(int n){
        if(n%2 !=0) {
            return false;
        }
        
        return true;
    }
    public static void main(String[] args) {
        boolean result = isEven(45);
        System.out.println(result);
    }
}
