package Problem4;
public abstract class Shape implements Scalable {
    protected String name;
    
    /**
     * Constructor for Shape
     * @param name the name of the shape
     */
    public Shape(String name) {
        this.name = name;
    }
    
    /**
     * Get the name of the shape
     * @return the shape's name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Abstract method to compute area - must be implemented by subclasses
     * @return the area of the shape
     */
    public abstract double area();
    
    /**
     * Abstract method to compute perimeter - must be implemented by subclasses
     * @return the perimeter of the shape
     */
    public abstract double perimeter();
    
    /**
     * String representation of the shape
     * @return string with name, area, and perimeter
     */
    @Override
    public String toString() {
        return String.format("Shape: %s, Area: %.2f, Perimeter: %.2f", 
                           name, area(), perimeter());
    }
}
