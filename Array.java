import java.util.*;

public class Array {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System. in);
        int arr[] = new int[5];
        for (int i = 0; i < 5; i++) {
            arr[i] = scanner.nextInt();

        }

        System.out.println(" Array Displayed : " );
        for (int i = 0; i < 5; i++) {
         System.out.println(arr[i]);
 
     }
     scanner.close();

    }
}
