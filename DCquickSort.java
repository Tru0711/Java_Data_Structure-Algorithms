public class DCquickSort{

    public static void quicksort(int arr[],int si,int ei){

        if(si >= ei){
            return;
        }
        int pIdx = partition(arr,si,ei);
        quicksort(arr, si, pIdx-1);
        quicksort(arr, pIdx+1, ei);
    }

    public static int partition(int arr[],int si,int ei){

       int pivot = arr[ei];
       int i = si - 1;

       for(int j = si ; j < ei ;j++){
         if(arr[j] < pivot){
            i++;
            //swap
            int temp = arr[j];
            arr[j]= arr[i];
            arr[i]=temp;
         }
       }
       i++;
       //swap
       int temp = pivot;
       arr[ei]=arr[i];
       arr[i]= temp;
       return i; 
    }
    public static void printArrays(int arr[]){
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print( arr[i]+" ");
        }
    }
    public static void main(String args[]){
        int arr[] = {2,7,1,4,9,3};
        quicksort(arr, 0, arr.length-1);
        printArrays(arr);
    }
}