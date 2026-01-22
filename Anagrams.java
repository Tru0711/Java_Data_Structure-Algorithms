import java.util.Arrays;

public class Anagrams {
    public static void main(String[] args) {
        String str1 = "race";
        String str2 = "care";
        anagrams(str1, str2);
        
    }

    public static void anagrams(String str1,String str2){
            char[] str1Arr = str1.toCharArray();
            char[] str2Arr = str2.toCharArray();

            Arrays.sort(str1Arr);
            Arrays.sort(str2Arr);

            System.out.println(Arrays.equals(str2Arr, str2Arr));

    }
}
