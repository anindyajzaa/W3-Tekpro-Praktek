public class Shape {
    private String color;
    private boolean filled;

    // No-arg constructor
    public Shape() {
        this.color = "green";
        this.filled = true;
    }

    // Constructor dengan parameter
    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    // Getter
    public String getColor() {
        return color;
    }

    public boolean isFilled() {
        return filled;
    }

    // Setter
    public void setColor(String color) {
        this.color = color;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    // toString()
    @Override
    public String toString() {
        return "A Shape with color of " + color +
                (filled ? " and filled" : " and Not filled");
    }
}