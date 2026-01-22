public class maximumOfThree {
    public static void main(String[] args) {
        int n1 = 15 , n2 = 34 , n3 = 1;
/* 
        if(n1 > n2 && n1 > n3){
            System.out.println("Maximum :"+ n1);
        }
        else if(n2 > n1 && n2 > n3 ){
            System.out.println("Maximum :"+ n2);
        }
        else {
            System.out.println("Maximum :"+ n3);
        }
*/
       int result = ((n1 > n2 && n1 > n3)? n1 : ((n2 > n1 && n2 > n3)?n2 : n3 )) ;
        System.out.println(result);
    }
}
