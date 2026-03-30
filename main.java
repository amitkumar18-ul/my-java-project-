class Area {

    double calculateArea(double radius) {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle = " + area);
        return area;
    }

    double calculateArea(double length, double breadth) {
        double area = length * breadth;
        System.out.println("Area of Rectangle = " + area);
        return area;
    }
}

public class Main {
    public static void main(String[] args) {

        Area obj = new Area();

        obj.calculateArea(5);
        obj.calculateArea(5, 4);
    }
}