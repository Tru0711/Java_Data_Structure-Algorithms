// public class ReacurTower {

//     public static void tower(int n){
      
//         if(n==1){
//            System.out.println(n);
//            incTower(n-1);
//            return;
//         }

//         System.out.println(n);
//         tower(n-1);
    
//     }
//     public static void incTower(int n){
//         if(n==1){
//             return;
//         }
//         tower(n-1);
//         System.out.println(n);
//     }
//     public static void main(String args[]){
//         int n = 5;
//         tower(n);
//     }
// }

public class ReFib{
    public static void main(String args[]){
        int n = 9;
    
        System.out.println(fib(n));
    }

    public static int fib(int n){
        // if (n==0)
        //      return 0;
        // if (n==1)
        //      return 1;
        if(n==1 || n==0){
            return n;
        }
        
        int lastTerm = fib(n-1);
        int seclastTerm = fib(n-2);
        int nthTerm = lastTerm + seclastTerm;
        return nthTerm;
    }
}