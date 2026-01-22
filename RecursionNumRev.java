public class RecursionNumRev {
    public static void reverseNum(int n){
        
        if(n==1){
            System.out.println(n);
            return;
        }
 
        System.out.print(n +" ");
        reverseNum(n-1);
    }
    public static void printInc(int n){
        if(n==1){ // 10
            System.out.print(n+" ");
            return;
        }
        printInc(n-1); 
        System.out.print(n+" ");
    }

    public static void main(String[] args) {
        int n = 10;
        printInc(n);
    }
}
