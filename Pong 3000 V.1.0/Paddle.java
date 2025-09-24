import greenfoot.*;


/**
 * A paddle is an object that goes back and forth. Though it would be nice if balls would bounce of it.
 * 
 * @author The teachers 
 * @version 1
 */
public class Paddle extends SmoothMover
{
    private int width;
    private int height;
    private int dx;
    private int hypotenuse;
    private double acceleration = 1.5;
    private int maxSpeed = 6;
    private int holdFrames = 0;

    /**
     * Constructs a new paddle with the given dimensions.
     */
    public Paddle(int width, int height)
    {
        this.width = width;
        this.height = height;
        this.hypotenuse = (int) Math.round(Math.sqrt(Math.pow(width / 2, 2) + Math.pow(height / 2, 2)));
        dx = 1;
        createImage();
    }

    /**
     * Act - do whatever the Paddle wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act() 
    {
        checkKeyPressed();
        //setLocation(getX() + dx, getY());
    }

    /**
     * Creates and sets an image for the paddle, the image will have the same dimensions as the paddles width and height.
     */
    private void createImage()
    {
        GreenfootImage image = new GreenfootImage("hor_gr_bx.png");
        image.scale(width, height);
        setImage(image);
    }
    
    public void checkKeyPressed()
    {
        boolean left = Greenfoot.isKeyDown("left");
        boolean right = Greenfoot.isKeyDown("right");
 
        if (left) 
        {
            dx = -2;
        }
        if (right) 
        {
            dx = 2;
        }

        if (left || right) {
            holdFrames++; // counting frames key is held

            // If held more than 10 frames → double acceleration
            double currentAccel = (holdFrames > 10) ? acceleration * 2 : acceleration;

            if (left)  dx -= currentAccel;
            if (right) dx += currentAccel;
        } else {
            // no key pressed → reset
            holdFrames = 0;
            dx = 0;
        }

        // limit max speed
        if (dx > maxSpeed) dx = maxSpeed;
        if (dx < -maxSpeed) dx = -maxSpeed;
        
        setLocation(getX() + dx, getY());
    }
    
    public int getHypotenuse(){
        return this.hypotenuse;
    }

}
