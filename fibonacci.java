public class fibonacci{
    public static void main(String[] args) {
        int n1 = 0 , n2 = 1 , result, num = 20;
        System.out.print(n1+" "+n2+" ");
        while(true){
            result = n1 + n2 ;
            if(result > num){
                break;
            }
            System.out.print(result +" ");
            n1 = n2;
            n2 = result;
        }
    }
}