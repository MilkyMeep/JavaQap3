package Problem2;

public class Point {
    // Private instance variables
    private float x = 0.0f;
    private float y = 0.0f;
    
    /**
     * Constructor with x and y coordinates
     * @param x the x-coordinate
     * @param y the y-coordinate
     */
    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Default constructor - creates point at origin (0,0)
     */
    public Point() {
        this.x = 0.0f;
        this.y = 0.0f;
    }
    
    /**
     * Get the x-coordinate
     * @return x-coordinate as float
     */
    public float getX() {
        return x;
    }
    
    /**
     * Set the x-coordinate
     * @param x the new x-coordinate
     */
    public void setX(float x) {
        this.x = x;
    }
    
    /**
     * Get the y-coordinate
     * @return y-coordinate as float
     */
    public float getY() {
        return y;
    }
    
    /**
     * Set the y-coordinate
     * @param y the new y-coordinate
     */
    public void setY(float y) {
        this.y = y;
    }
    
    /**
     * Set both x and y coordinates
     * @param x the new x-coordinate
     * @param y the new y-coordinate
     */
    public void setXY(float x, float y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Get both x and y coordinates as an array
     * @return float array containing [x, y]
     */
    public float[] getXY() {
        return new float[]{x, y};
    }
    
    /**
     * String representation of the Point object
     * @return string in format "(x,y)"
     */
    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}