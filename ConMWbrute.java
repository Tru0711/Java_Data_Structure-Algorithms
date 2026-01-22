
import java.util.ArrayList;

public class ConMWbrute {
    public static void main(String args[]){
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println(height);
    //   System.out.println("Brute force approch=>");
    //     int maxWater = 0 ;
    //     for(int i = 0 ; i<height.size();i++){
    //         for(int j  = i+1 ; j<height.size();j++){
    //             int ht = Math.min(height.get(i), height.get(j));
    //             int wd = j-i;
    //             int water = ht * wd;
    //             maxWater = Math.max(maxWater,water);
    //         }

    //     }
    //     System.out.println(maxWater);
      System.out.println(mostwater(height));
    }
    public static int mostwater(ArrayList<Integer> height){

        int lp = 0;
        int rp = height.size()-1;
        int maxWater = 0;
        while(lp < rp){
            int ht = Math.min(height.get(lp), height.get(rp));
            int wd = rp - lp;
            int curr = ht * wd;
            maxWater = Math.max(maxWater, curr);
            if(height.get(lp) < height.get(rp)){
                lp++;
            }else{
                rp--;
            }
        }
    return maxWater;

    }
}
