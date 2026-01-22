public class TowOfHanoi {
    public static void toh(int n,int A,int C,int B){
        if(n==0){
            return;
        }
        toh(n-1, A, B, C);
        System.out.println("Moving "+ n +"th disc from "+A + " to "+ C);
        toh(n-1, B, C, A);
    }
    public static void main(String args[]){
        toh(3, 10, 30, 20);

    }
}
