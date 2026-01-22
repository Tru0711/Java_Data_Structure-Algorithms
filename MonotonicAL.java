
import java.util.ArrayList;
import java.util.Collections;

public class MonotonicAL {
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(3);
        System.out.println(monotonic(list));
        System.out.println(issorted(list));
    }
    
    public static boolean  issorted(ArrayList<Integer> list){
          ArrayList<Integer> dlist = new ArrayList<>(list);
          Collections.sort(dlist);
          ArrayList<Integer> dlist2 = new ArrayList<>(list);
          Collections.sort(dlist2,Collections.reverseOrder());
        // comparision of two cases
         return list.equals(dlist) || list.equals(dlist2);
    }

    public static boolean monotonic(ArrayList<Integer> list){

        
        for(int i = 0 ; i< list.size()-1;i++){
            if(list.get(i) > list.get(i+1) && list.get(i) < list.get(i+1))
            {
                return false;
            }  
        
        }
        return true;
    }
}
