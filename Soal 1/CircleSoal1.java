public class CircleSoal1 {
    private double radius;
    private String color;

    // Default constructor
    public CircleSoal1() {
        this.radius = 1.0;
        this.color = "red";
    }

    // Constructor dengan radius
    public CircleSoal1(double radius) {
        this.radius = radius;
        this.color = "red";
    }

    // Constructor dengan radius dan color
    public CircleSoal1(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    // Getter radius
    public double getRadius() {
        return radius;
    }

    // Getter color
    public String getColor() {
        return color;
    }

    // Setter color
    public void setColor(String color) {
        this.color = color;
    }

    // Hitung luas lingkaran
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle[radius=" + radius + ", color=" + color + "]";
    }
}