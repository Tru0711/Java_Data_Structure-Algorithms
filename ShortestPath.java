public class ShortestPath {
    /*
         N -> y+1
         S -> y-1
         W -> x-1
         E -> x+1
     */
    public static double getShortestPath(String path){
        int x = 0 ,y = 0;
        for(int i=0 ; i< path.length();i++){
            char dir = path.charAt(i);

            // South
            if(dir == 'S'){
                y--;
            }
            else if(dir == 'N'){
                y++;
            }
            else if(dir == 'W'){
                x--;
            }
            else if(dir == 'E'){
                x++;
            }
        }
        int X2 =x*x;
        int Y2 =y*y;
        return Math.sqrt(X2 + Y2);
    }
    public static void main(String[] args) {
        String path = "WNEENESENNN";
        System.out.println(getShortestPath(path));
    }
}
