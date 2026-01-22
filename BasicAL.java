
import java.util.ArrayList;

public class BasicAL {
    public static void main(String args[]){

        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(2);
        list.add(30);
        list.add(4);
        list.add(15);
        // System.out.println(list);
        // list.add(1,6);
        // System.out.println(list);

        // int element = list.get(3);
        // System.out.println(element);
        // list.remove(element);
        // System.out.println(list);

        // list.set(2,10);
        // System.out.println(list);
        // System.out.println(list.contains(10));
        // System.out.println(list.size());
        // System.out.println("-------------------------------");
        // for(int i = list.size()-1 ; i >= 0 ;i--){
        //     System.out.print(list.get(i)+" ");
        // }
        // System.out.println("-------------------------------");
        // int max = Integer.MIN_VALUE;
        // for(int i = 0;i< list.size();i++){
        //     if(max < list.get(i)){
        //         max = list.get(i);
        //     }
        // }
        // System.out.println(max);
        // System.out.println("-------------------------------");
        // int idx1 = 2;
        // int idx2 = 3;
        // int temp = list.get(idx1);
        // list.set(idx1,list.get(idx2));
        // list.set(idx2,temp);
        // System.out.println(list);

        // System.out.println("sorting:");
        // // use collections class 
        // Collections.sort(list);
        // System.out.println(list);
        // // for reverse order
        // Collections.sort(list,Collections.reverseOrder());
        // System.out.println(list);
    // System.out.println("MultiDimension List");
    // ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
    // ArrayList<Integer> list1 = new ArrayList<>();
    // list1.add(9);
    // list1.add(10);
    // list1.add(11);

    // ArrayList<Integer> list2 = new ArrayList<>();
    // list2.add(12);
    // list2.add(22);
    // list2.add(23);
    // mainList.add(list1);
    // mainList.add(list2);
    // System.out.println(mainList);
    // System.out.println("------------------------------");
    ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
    ArrayList<Integer> list1 = new ArrayList<>();
    ArrayList<Integer> list2 = new ArrayList<>();
    ArrayList<Integer> list3 = new ArrayList<>();
    for(int i = 1;i <=5 ; i++){
        list1.add(i*1);
        list2.add(i*2);
        list3.add(i*3);
    }
    mainList.add(list1);
    mainList.add(list2);
    mainList.add(list3);
    System.out.println(mainList);


    }
}
