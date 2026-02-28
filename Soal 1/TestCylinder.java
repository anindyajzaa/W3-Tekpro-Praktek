public class TestCylinder {
    public static void main(String[] args) {

        // 1. Default constructor
        Cylinder c1 = new Cylinder();
        System.out.println("Cylinder 1:");
        System.out.println(" radius = " + c1.getRadius());
        System.out.println(" height = " + c1.getHeight());
        System.out.println(" base area = " + c1.getArea());
        System.out.println(" volume = " + c1.getVolume());
        System.out.println(c1); // test toString()
        System.out.println();

        // 2. Constructor dengan height saja
        Cylinder c2 = new Cylinder(10.0);
        System.out.println("Cylinder 2:");
        System.out.println(" radius = " + c2.getRadius());
        System.out.println(" height = " + c2.getHeight());
        System.out.println(" base area = " + c2.getArea());
        System.out.println(" volume = " + c2.getVolume());
        System.out.println(c2); // test toString()
        System.out.println();

        // 3. Constructor dengan radius dan height
        Cylinder c3 = new Cylinder(2.0, 10.0);
        System.out.println("Cylinder 3:");
        System.out.println(" radius = " + c3.getRadius());
        System.out.println(" height = " + c3.getHeight());
        System.out.println(" base area = " + c3.getArea());
        System.out.println(" volume = " + c3.getVolume());
        System.out.println(c3); // test toString()
        System.out.println();

        // 4. Constructor lengkap (radius, height, color)
        Cylinder c4 = new Cylinder(3.0, 5.0, "blue");
        System.out.println("Cylinder 4:");
        System.out.println(" radius = " + c4.getRadius());
        System.out.println(" height = " + c4.getHeight());
        System.out.println(" color = " + c4.getColor());
        System.out.println(" base area = " + c4.getArea());
        System.out.println(" volume = " + c4.getVolume());
        System.out.println(c4); // test toString()
    }
}