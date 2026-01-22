
import java.util.ArrayList;

public class PairSumAL {
    public static boolean  pairsumbrute(ArrayList<Integer> list , int target){
        
        for(int i = 0; i< list.size();i++){
            for(int j = i+1 ; j < list.size();j++){
                if(list.get(i)+list.get(j) == target){
                    return true;
                }
            }
        }
        return false;

    }

    public static boolean optPairSum(ArrayList<Integer> list,int target){

        int lp = 0;
        int rp = list.size()-1;

        while(lp != rp){
           if(list.get(lp)+list.get(rp)==target){
            return true;
           }
           else if ( list.get(lp)+ list.get(rp) <target){
            lp++;
           }else{
            rp--;
           }
        }
        return false;
    }

    public static boolean rotatedSortedPairsum(ArrayList<Integer> list, int target){

        int breakPoint = -1;
        int n = list.size();
        for(int i = 0;i<list.size();i++){
            if(list.get(i) > list.get(i+1)){
                breakPoint=i;
                break;
            }
        }
        int lp = breakPoint+1;
        int rp = breakPoint;

        while(lp != rp){
            if(list.get(lp)+list.get(rp)==target){
                return true;
            }
            if (list.get(lp)+list.get(rp) < target ){
                lp = (lp+1)%n;
            }
            else{
                rp = (n+rp-1)%n;
            }
        }
      return false;     
    }

    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(5);
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(rotatedSortedPairsum(list,99));
    }
}
