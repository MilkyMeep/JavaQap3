package Problem4;

public class EquilateralTriangle extends Triangle {
    
    /**
     * Constructor for EquilateralTriangle
     * @param side length of all sides
     */
    public EquilateralTriangle(double side) {
        super(side, side, side);
        this.name = "Equilateral Triangle";
        
        if (side <= 0) {
            System.out.println("Error: Equilateral triangle side must be positive");
            System.exit(1);
        }
    }
    
    /**
     * Compute area of equilateral triangle
     * @return area = (√3 / 4) * side²
     */
    @Override
    public double area() {
        return (Math.sqrt(3) / 4) * side1 * side1;
    }
    
    /**
     * Get the side length
     * @return side length
     */
    public double getSide() {
        return side1;
    }
    
    /**
     * Scale the equilateral triangle by multiplying the side by the factor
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
