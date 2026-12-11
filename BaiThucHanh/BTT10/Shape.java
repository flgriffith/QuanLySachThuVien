package baitaptuan10;

public abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Phương thức trừu tượng: lớp con bắt buộc phải cài đặt
    public abstract double getArea();

    @Override
    public String toString() {
        return "Shape[color=" + color + "]";
    }
}
