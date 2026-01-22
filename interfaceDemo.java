public class interfaceDemo {
    public static void main(String[] args) {
        Queen q = new Queen();
        q.moves();

        Rook r = new Rook();
        r.moves();

        pawn p = new pawn();
        p.moves();

        King k = new King();
        k.moves();
    }
}
interface ChessPlayer{
    void moves();
}

class Queen implements ChessPlayer{
    @Override
   public void moves(){
    System.out.println("Queen --->>>");
    System.out.println("           up , down , vertical , horizantal");
   }
}
class Rook implements ChessPlayer{
    @Override
    public void moves(){
        System.out.println("Rook --->>>");
        System.out.println("        horizantal and vertical ..only straight");
    }
}
class pawn implements ChessPlayer{
    @Override
    public void moves(){
        System.out.println("Pawn ---->>>");
        System.out.println("        forward 1 step");
    }
}
class King implements ChessPlayer{
    @Override
    public void moves(){
        System.out.println("King ---->>");
        System.out.println("           up , down , vertical , horizantal but only by one step");
    }
}