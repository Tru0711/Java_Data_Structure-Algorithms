public class prime {
    public static void main(String[] args) {
        int n = 15;
        int div = 2;
        boolean isPrime = true;
        while(div<n){
            if (n % div == 0){
                System.out.println("Number is not Prime");
                isPrime = false ;
                break;
            }
          div++;
        }

        if (isPrime){
            System.out.println("Number is Prime");
        }
    }
    
}
