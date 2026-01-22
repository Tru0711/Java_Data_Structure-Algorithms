
import java.util.ArrayList;

public class FindLonelyAL {
    public static ArrayList<Integer> lonely(ArrayList<Integer> list){
        ArrayList<Integer> finallist = new ArrayList<>();

        for(int i=0 ; i < list.size();i++){
           int num = list.get(i);
           int x = num+1;
           int y = num-1;
           if(!list.contains(x)&&!list.contains(y)){
            finallist.add(num);
           }

        }
        return finallist;


    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(2);
        list.add(5);
        list.add(9);
        
        System.out.println(lonely(list));
    }
    
}
