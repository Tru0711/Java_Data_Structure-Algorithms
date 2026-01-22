public class majorityElement {
           public static int majorityINArr(int arr[]){
            int majority = arr[0];
            int votes = 0;

            for(int i = 1; i< arr.length ; i++){
                if(votes == 0){
                    votes++;
                    majority=arr[i];
                }
                else if(majority==arr[i]){
                    votes++;
                }
                else{
                    votes--;
                }
            }
            int count = 0;
            for (int i = 0; i < arr.length; i++) {
                 if (arr[i] == majority) {
                    count++;
             }
          }

            return count > arr.length/2 ? majority :-1;
           }  
           public static void main(String args[]){
            int arr[] = {3,1,1,1,1,1,3,2,2};
            int s = majorityINArr(arr);
            System.out.println(s);
           }  
}
