class Box {
    double width, height, depth;

    Box() {
        width = 1.0;
        height = 1.0;
        depth = 1.0;
    }

    Box(double side) {
        width = side;
        height = side;
        depth = side;
    }

    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    double getVolume() {
        return width * height * depth;
    }
}

public class DCD{
    public static void main(String[] args) {
        Box box1 = new Box();                  
        Box box2 = new Box(5.0);               
        Box box3 = new Box(5.0, 7.0, 8.0);     
        System.out.println("Volume of box1 (Default): " + box1.getVolume());
        System.out.println("Volume of box2 (Cube): " + box2.getVolume());
        System.out.println("Volume of box3 (Parameterized): " + box3.getVolume());
    }
}