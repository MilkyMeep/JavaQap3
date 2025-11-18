package Problem4;
public class Demo {
    
    /**
     * Static method to scale all scalable objects in an array
     * @param scalableArray array of Scalable objects
     * @param factor the scaling factor to apply
     */
    public static void scaleAll(Scalable[] scalableArray, double factor) {
        System.out.printf("\nScaling all objects by factor: %.1f%n", factor);
        for (Scalable scalable : scalableArray) {
            scalable.scale(factor);
        }
    }
    
    /**
     * Main method to demonstrate shape hierarchy with scaling
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== SHAPE HIERARCHY WITH SCALING DEMONSTRATION ===\n");
        
        // Create various shapes
        Shape[] shapes = new Shape[6];
        
        // Create different shapes
        shapes[0] = new Circle(5.0);
        shapes[1] = new Ellipse(4.0, 3.0);
        shapes[2] = new Triangle(3.0, 4.0, 5.0);
        shapes[3] = new EquilateralTriangle(6.0);
        shapes[4] = new Circle(2.5);
        shapes[5] = new Triangle(5.0, 12.0, 13.0);
        
        // Display all shapes before scaling
        System.out.println("=== SHAPES BEFORE SCALING ===");
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
        
        // Create a Scalable array from shapes (all shapes implement Scalable)
        Scalable[] scalableShapes = new Scalable[shapes.length];
        for (int i = 0; i < shapes.length; i++) {
            scalableShapes[i] = (Scalable) shapes[i];
        }
        
        // Scale all shapes by factor 2.0
        scaleAll(scalableShapes, 2.0);
        
        // Display all shapes after scaling
        System.out.println("\n=== SHAPES AFTER SCALING BY 2.0 ===");
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
        
        // Demonstrate specific scaling effects
        System.out.println("\n=== DETAILED SCALING ANALYSIS ===");
        
        // Test circle scaling
        Circle circle = (Circle) shapes[0];
        System.out.printf("Circle scaled from radius 5.0 to %.1f (Area increased from ~78.54 to %.2f)%n",
                         circle.getRadius(), circle.area());
        
        // Test ellipse scaling
        Ellipse ellipse = (Ellipse) shapes[1];
        System.out.printf("Ellipse scaled from axes (4.0, 3.0) to (%.1f, %.1f)%n",
                         ellipse.getMajorAxis(), ellipse.getMinorAxis());
        
        // Test triangle scaling
        Triangle triangle = (Triangle) shapes[2];
        double[] sides = triangle.getSides();
        System.out.printf("Triangle scaled from sides (3.0, 4.0, 5.0) to (%.1f, %.1f, %.1f)%n",
                         sides[0], sides[1], sides[2]);
        
        // Scale by different factors
        System.out.println("\n=== MULTIPLE SCALING OPERATIONS ===");
        
        // Scale down by 0.5 (back to original size)
        scaleAll(scalableShapes, 0.5);
        System.out.println("\nAfter scaling by 0.5 (back to original):");
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
        
        // Scale up by 1.5
        scaleAll(scalableShapes, 1.5);
        System.out.println("\nAfter scaling by 1.5:");
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
        
        // Test edge case
        System.out.println("\n=== TESTING EDGE CASE ===");
        Circle smallCircle = new Circle(1.0);
        System.out.println("Before invalid scaling: " + smallCircle);
        smallCircle.scale(0); // This should print error message
        System.out.println("After invalid scaling: " + smallCircle); // Should be unchanged
    }
}