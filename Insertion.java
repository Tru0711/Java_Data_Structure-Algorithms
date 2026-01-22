public class Insertion{
   
      public static void insertionSort(int arr[]){
        for(int i=1 ; i < arr.length ; i++){
            int curr  = arr[i];
            int prev = i-1;
            while(prev >= 0 && arr[prev] > curr){

                arr[prev+1] = arr[prev];
                prev--;
            }
            // inerstion
            arr[prev+1] = curr;
        }
      }
      public static void printArrays(int arr[]){
        for(int i=0 ; i < arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
      }


    public static void main(String[] args) {
        int arr[] = {55,44,33,22,11};
        insertionSort(arr);
        printArrays(arr);

    }
}