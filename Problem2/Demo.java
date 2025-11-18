
package Problem2;
public class Demo {
    
    /**
     * Main method to demonstrate Point and MovablePoint functionality
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=== POINT DEMONSTRATION ===");
        
        // Test Point class
        Point p1 = new Point(3.5f, 4.2f);
        System.out.println("Point p1: " + p1.toString());
        System.out.println("p1 coordinates: (" + p1.getX() + ", " + p1.getY() + ")");
        
        Point p2 = new Point();
        System.out.println("Default Point p2: " + p2.toString());
        
        p2.setXY(1.1f, 2.2f);
        System.out.println("After setXY(1.1, 2.2), p2: " + p2.toString());
        
        float[] coords = p2.getXY();
        System.out.println("p2 coordinates array: [" + coords[0] + ", " + coords[1] + "]");
        
        System.out.println("\n=== MOVABLE POINT DEMONSTRATION ===");
        
        // Test MovablePoint class
        Movablepoint mp1 = new Movablepoint(0.0f, 0.0f, 1.5f, 2.0f);
        System.out.println("MovablePoint mp1: " + mp1.toString());
        System.out.println("mp1 speed: (" + mp1.getXSpeed() + ", " + mp1.getYSpeed() + ")");
        
        Movablepoint mp2 = new Movablepoint();
        System.out.println("Default MovablePoint mp2: " + mp2.toString());
        
        // Test movement
        System.out.println("\n=== MOVEMENT DEMONSTRATION ===");
        Movablepoint movingpoint = new Movablepoint(0.0f, 0.0f, 2.0f, 3.0f);
        System.out.println("Initial position: " + movingpoint.toString());
        
        movingpoint.move();
        System.out.println("After first move: " + movingpoint.toString());
        
        movingpoint.move();
        System.out.println("After second move: " + movingpoint.toString());
        
        // Test speed change and movement
        System.out.println("\n=== SPEED CHANGE DEMONSTRATION ===");
        Movablepoint changingPoint = new Movablepoint(10.0f, 10.0f, 1.0f, 1.0f);
        System.out.println("Initial: " + changingPoint.toString());
        
        changingPoint.move();
        System.out.println("After move with speed (1,1): " + changingPoint.toString());
        
        changingPoint.setSpeed(2.0f, -1.0f);
        System.out.println("Speed changed to (2,-1)");
        
        changingPoint.move();
        System.out.println("After move with new speed: " + changingPoint.toString());
        
        changingPoint.move();
        System.out.println("After another move: " + changingPoint.toString());
        
        // Test method chaining
        System.out.println("\n=== METHOD CHAINING DEMONSTRATION ===");
        Movablepoint chainPoint = new Movablepoint(0.0f, 0.0f, 1.0f, 1.0f);
        System.out.println("Initial: " + chainPoint.toString());
        
        chainPoint.move().move().move();
        System.out.println("After 3 chained moves: " + chainPoint.toString());
        
        // Demonstrate inheritance
        System.out.println("\n=== INHERITANCE DEMONSTRATION ===");
        Point polymorphicPoint = new Movablepoint(5.0f, 5.0f, 0.5f, 0.5f);
        System.out.println("Polymorphic point (Point reference to MovablePoint): " + polymorphicPoint.toString());
    }
}
