/**
 * Represents a rectangle with a width and a height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given width and height.
     *
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return the area (width multiplied by height)
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the scaling factor
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Returns whether this rectangle has a strictly larger area than another rectangle.
     *
     * @param other the other rectangle to compare against
     * @return true if this rectangle's area is greater than other's area, false otherwise
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}