package baitaptuan10;

public class test10 {
    public static void main(String[] args) {
        Shape rect = new Rectangle("Red", 5, 4);
        Shape tri = new Triangle("Blue", 6, 3);

        System.out.println(rect);
        System.out.println("Area: " + rect.getArea());

        System.out.println(tri);
        System.out.println("Area: " + tri.getArea());
    }
}
