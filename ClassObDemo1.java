public class ClassObDemo1 extends pen {
    public static void main(String[] args) {
    
        pen p = new pen();
        p.setColor("Red");
        p.setTip(15);
        p.display();
    }
   
}

class pen {
     String color;
     int tip;
    public void setColor(String color)
    {
        this.color=color;
    }

    public void setTip(int tip)
    {
        this.tip = tip;
    }

    public void display() {
        System.out.println("Given color :" + color);
        System.out.println("Given tip : "+ tip);
    }
}