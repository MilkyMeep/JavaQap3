package Problem2;
public class Movablepoint extends Point {
    // Private instance variables for speed
    private float xSpeed = 0.0f;
    private float ySpeed = 0.0f;
    
    /**
     * Constructor with coordinates and speed
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @param xSpeed the speed in x-direction
     * @param ySpeed the speed in y-direction
     */
    public Movablepoint(float x, float y, float xSpeed, float ySpeed) {
        super(x, y);  // Call parent constructor
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }
    
    /**
     * Default constructor - creates movable point at origin with zero speed
     */
    public Movablepoint() {
        super();  // Call default parent constructor
        this.xSpeed = 0.0f;
        this.ySpeed = 0.0f;
    }
    
    /**
     * Get the x-speed
     * @return x-speed as float
     */
    public float getXSpeed() {
        return xSpeed;
    }
    
    /**
     * Set the x-speed
     * @param xSpeed the new x-speed
     */
    public void setXSpeed(float xSpeed) {
        this.xSpeed = xSpeed;
    }
    
    /**
     * Get the y-speed
     * @return y-speed as float
     */
    public float getYSpeed() {
        return ySpeed;
    }
    
    /**
     * Set the y-speed
     * @param ySpeed the new y-speed
     */
    public void setYSpeed(float ySpeed) {
        this.ySpeed = ySpeed;
    }
    
    /**
     * Set both x and y speed
     * @param xSpeed the new x-speed
     * @param ySpeed the new y-speed
     */
    public void setSpeed(float xSpeed, float ySpeed) {
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }
    
    /**
     * Get both x and y speed as an array
     * @return float array containing [xSpeed, ySpeed]
     */
    public float[] getSpeed() {
        return new float[]{xSpeed, ySpeed};
    }
    
    /**
     * Move the point by adding speed to current coordinates
     * @return the current MovablePoint object (for method chaining)
     */
    public Movablepoint move() {
        // Using getters and setters as required since x and y are private in parent
        setX(getX() + xSpeed);
        setY(getY() + ySpeed);
        return this;
    }
    
    /**
     * String representation of the MovablePoint object
     * @return string in format "(x,y),speed=(xSpeed,ySpeed)"
     */
    @Override
    public String toString() {
        return super.toString() + ",speed=(" + xSpeed + "," + ySpeed + ")";
    }
}