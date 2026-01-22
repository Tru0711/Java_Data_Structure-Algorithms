public class LargestString {
    public static void main(String[] args) {
        String cars[] = {"Honda","Suzuki","odi","Mahindra"};

        String largest = cars[0];
        for(int i = 1; i< cars.length;i++){
            if( largest.compareToIgnoreCase(cars[i]) < 0){
                largest=cars[i];
            }

        }
        System.out.println(largest);

    }
}
