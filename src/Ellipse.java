package Problem4;

public class Ellipse extends Shape {
    protected double a; // major axis
    protected double b; // minor axis
    
    /**
     * Constructor for Ellipse
     * @param axis1 first axis value
     * @param axis2 second axis value
     */
    public Ellipse(double axis1, double axis2) {
        super("Ellipse");
        // Assign larger value to a (major axis) and smaller to b (minor axis)
        this.a = Math.max(axis1, axis2);
        this.b = Math.min(axis1, axis2);
        
        if (a <= 0 || b <= 0) {
            System.out.println("Error: Ellipse axes must be positive values");
            System.exit(1);
        }
    }
    
    /**
     * Compute the area of the ellipse
     * @return area = π * a * b
     */
    @Override
    public double area() {
        return Math.PI * a * b;
    }
    
    /**
     * Compute the perimeter of the ellipse using the approximation formula
     * Perimeter = π * √[2(a² + b²) - (a - b)²/2]
     * @return approximate perimeter of the ellipse
     */
    @Override
    public double perimeter() {
        return Math.PI * Math.sqrt(2 * (a * a + b * b) - Math.pow(a - b, 2) / 2);
    }
    
    /**
     * Get the major axis
     * @return major axis value
     */
    public double getMajorAxis() {
        return a;
    }
    
    /**
     * Get the minor axis
     * @return minor axis value
     */
    public double getMinorAxis() {
        return b;
    }
    
    /**
     * Scale the ellipse by multiplying both axes by the factor
     * @param factor the scaling factor
     */
    @Override
    public void scale(double factor) {
        if (factor <= 0) {
            System.out.println("Error: Scaling factor must be positive");
            return;
        }
        this.a *= factor;
        this.b *= factor;
    }
}