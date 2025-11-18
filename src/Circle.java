package Problem4;

public class Circle extends Ellipse {
    
    /**
     * Constructor for Circle
     * @param radius the radius of the circle
     */
    public Circle(double radius) {
        super(radius, radius); // Both axes are equal for a circle
        this.name = "Circle";
        
        if (radius <= 0) {
            System.out.println("Error: Circle radius must be positive");
            System.exit(1);
        }
    }
    
    /**
     * Get the radius of the circle
     * @return the radius
     */
    public double getRadius() {
        return a; // For circle, a = b = radius
    }
    
    /**
     * Compute area of circle
     * @return area = π * r²
     */
    @Override
    public double area() {
        return Math.PI * a * a;
    }
    
    /**
     * Compute perimeter of circle
     * @return perimeter = 2 * π * r
     */
    @Override
    public double perimeter() {
        return 2 * Math.PI * a;
    }
    
    /**
     * Scale the circle by multiplying radius by the factor
     * @param factor the scaling factor
     */
    @Override
    public void scale(double factor) {
        if (factor <= 0) {
            System.out.println("Error: Scaling factor must be positive");
            return;
        }
        this.a *= factor;
        this.b *= factor; // Keep both axes equal
    }
}
