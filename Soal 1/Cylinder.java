public class Cylinder extends CircleSoal1 {

    private double height;

    // Default constructor
    public Cylinder() {
        super(); // panggil constructor Circle()
        this.height = 1.0;
    }

    // Constructor tinggi saja
    public Cylinder(double height) {
        super();
        this.height = height;
    }

    // Constructor radius dan height
    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    // Constructor lengkap
    public Cylinder(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    @Override //override getArea()
    public double getArea() {
        return 2 * Math.PI * getRadius() * height
            + 2 * super.getArea();
    }

    public double getVolume() {
        return super.getArea() * height;
    }

    @Override
    public String toString() {
        return "Cylinder: subclass of " 
            + super.toString() 
            + ", height=" + height;
    }
}