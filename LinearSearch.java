
public class LinearSearch {
    public static void main(String[] args) {
        
        int[] arr = {12,23,53,1,5,7};
        int target = 1;

        int index = linearSearch(arr, target);

        if (index != -1) {
            System.out.println("target found at index :" + index);
        } else {
            System.out.println("Target Not Found");
        }

    }
    public static int linearSearch(int arr[], int target) {

        for (int i = 0; i < arr.length; i++) {
            if (target == arr[i]) {
                return i;
            }

        }
        return -1;
    }
}

//  target found at index :3