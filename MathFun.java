public class MathFun {
    /*
     a.Math.min( )
     b.Math.max( )
     c.Math.sqrt( )
     d.Math.pow( )
     e.Math.avg( )
     f.Math.abs( )
     */
    public static void mathFunctions(){
        int x = 49 ;
        int y = 67 ;
        int a = 2;
        int b = 3;
        System.out.println("Minimum from "+x+" and "+y +" is "+ (int)Math.min(x, y));
        System.out.println("=======================================================");
        System.out.println("Maximum from "+x+" and "+y +" is "+ (int)Math.max(x, y));
        System.out.println("=======================================================");
        System.out.println("Square root of "+x+" is "+ Math.sqrt(x));
        System.out.println("=======================================================");
        System.out.println("Power of "+a+" raise to "+b +" is "+ (int)Math.pow(a, b));
        System.out.println("=======================================================");
        System.out.println("Absolute Value is " + Math.abs(x));
        System.out.println("=======================================================");

    }
    public static void main(String[] args) {
        mathFunctions();
    }
}
