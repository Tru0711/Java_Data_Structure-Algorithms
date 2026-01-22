public class TilingProblem {
    public static int tiling(int n){
// The logic of tiling problem is same as fibonacci series problem

        if(n==0 || n==1){ // if n=0 then 0 and if n=1 then 1
            return 1; // ===========>>>> here return one ---> important note
        }
        // vertical choice
        int fnm1 = tiling(n-1); 

        // horizantal choice

        int fnm2 = tiling(n-2); 
        int fn = fnm1+fnm2; 
        return fn;
    }

    public static void main(String[] args) {
        System.out.println(tiling(2));

      /* 
       char ch = 'a';
       char ch1 = 'c';
       System.out.println((int)ch - (int)ch1);
       */
    }

}
