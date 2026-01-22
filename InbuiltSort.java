// if want array in reverse order use COLLECTIONS
 import java.util.Arrays;
 import java.util.Collections; 
 
 // array types integer required while use collectiobs

public class InbuiltSort {
    public static void main(String[] args) {
        Integer[] arr ={2,7,0,4,9,3};
         //  Arrays.sort(arr,0,4); -> with starting index and ending index
         //   Arrays.sort(arr);
         //  printArray(arr);

         // For Revese Order use collections
        
         Arrays.sort(arr,Collections.reverseOrder());
         printArray(arr);


        
    }
    public static void printArray(Integer arr[]){
        for(int i=0 ; i < arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
    }
}

