package Problem4;

public class Triangle extends Shape {
    protected double side1;
    protected double side2;
    protected double side3;
    
    /**
     * Constructor for Triangle
     * @param side1 first side length
     * @param side2 second side length
     * @param side3 third side length
     */
    public Triangle(double side1, double side2, double side3) {
        super("Triangle");
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
        
        // Check triangle inequality condition
        if (!isValidTriangle(side1, side2, side3)) {
            System.out.println("Error: Invalid triangle sides - " +
                             "must satisfy triangle inequality: " +
                             "side1 + side2 > side3, " +
                             "side2 + side3 > side1, " +
                             "side3 + side1 > side2");
            System.exit(1);
        }
    }
    
    /**
     * Check if three sides can form a valid triangle
     * @param a first side
     * @param b second side
     * @param c third side
     * @return true if valid triangle, false otherwise
     */
    private boolean isValidTriangle(double a, double b, double c) {
        return (a > 0 && b > 0 && c > 0) &&
               (a + b > c) &&
               (b + c > a) &&
               (c + a > b);
    }
    
    /**
     * Compute the area using Heron's formula
     * @return area of the triangle
     */
    @Override
    public double area() {
        double s = perimeter() / 2; // semi-perimeter
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    
    /**
     * Compute the perimeter
     * @return perimeter = side1 + side2 + side3
     */
    @Override
    public double perimeter() {
        return side1 + side2 + side3;
    }
    
    /**
     * Get the three sides as an array
     * @return array of side lengths
     */
    public double[] getSides() {
        return new double[]{side1, side2, side3};
    }
    
    /**
     * Scale the triangle by multiplying all sides by the factor
     * @param factor the scaling factor
     */
    @Override
    public void scale(double factor) {
        if (factor <= 0) {
            System.out.println("Error: Scaling factor must be positive");
            return;
        }
        this.side1 *= factor;
        this.side2 *= factor;
        this.side3 *= factor;
    }
}
