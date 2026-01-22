public class EvenOddBit {
    public static void evenOdd(int num){
        int bitMask = 1;
        if((num & bitMask) == 0){
            System.out.println("Even Numbers");
        }
        else{
            System.out.println("Odd numbers");
        }
    }
    public static void main(String[] args) {
        evenOdd(3);
        evenOdd(11);
        evenOdd(4);
    }
}
