import greenfoot.*;
import java.util.*;

/**
 * A Ball is a thing that bounces of walls and paddles (or at least i should).
 * 
 * @author The teachers 
 * @version 1
 */
public class Ball extends SmoothMover
{
    private static final int BALL_SIZE = 25;
    private static final int BOUNCE_DEVIANCE_MAX = 5;
    private static final int STARTING_ANGLE_WIDTH = 90;
    private static final int DELAY_TIME = 100;

    private int speed;
    private boolean hasBouncedHorizontally;
    private boolean hasBouncedVertically;
    private int delay;
    private Random r = new Random();
    private int counter = 0;
    GreenfootImage ballImg = new GreenfootImage("ball_white.png");
    private boolean ignoreIntersections = true;
    private int ignoreCounter = 100;
    
    

    /**
     * Contructs the ball and sets it in motion!
     */
    public Ball()
    {
        ballImg.scale(25, 25);
        setImage(ballImg);
        init();
    }

    /**
     * Act - do whatever the Ball wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act() 
    {
        if (delay > 0)
        {
            delay--;
        }
        else
        {
            move(speed);
            hitPaddle();
            if (! ignoreIntersections){
                hitSecondPaddle();
            }
            hitComputerPaddle();
            ignoreController();
            checkBounceOffWalls();
            checkRestart();
        }
    }
    
    public void ignoreController(){
        if (ignoreCounter > 0){
            ignoreCounter--;
        }
        else {
            ignoreIntersections = false;
        }
    }
    

    /**
     * Returns true if the ball is touching one of the side walls.
     */
    private boolean isTouchingSides()
    {
        return (getX() <= BALL_SIZE/2 || getX() >= getWorld().getWidth() - BALL_SIZE/2);
        
    }

    /**
     * Returns true if the ball is touching the ceiling.
     */
    private boolean isTouchingCeiling()
    {
        return (getY() <= BALL_SIZE/2);
    }

    /**
     * Returns true if the ball is touching the floor.
     */
    private boolean isTouchingFloor()
    { 
        return (getY() >= getWorld().getHeight() - BALL_SIZE/2);
    }

    /**
     * Check to see if the ball should bounce off one of the walls.
     * If touching one of the walls, the ball is bouncing off.
     */
    private void checkBounceOffWalls()
    {
        if (isTouchingSides())
        {
            if (! hasBouncedHorizontally)
            {
                Greenfoot.playSound("wall_sound.wav");
                revertHorizontally();
            }
        }
        else
        {
            hasBouncedHorizontally = false;
        }
    }

    /**
     * Check to see if the ball should bounce off the ceiling.
     * If touching the ceiling the ball is bouncing off.
     */
    /*private void checkBounceOffCeiling(){
        if (isTouchingCeiling())
        {
            if (! hasBouncedVertically)
            {
                Greenfoot.playSound("roof_sound.wav");
                revertVertically();
            }
        }
        else
        {
            hasBouncedVertically = false;
        }
    }*/

    /**
     * Check to see if the ball should be restarted.
     * If touching the floor the ball is restarted in initial position and speed.
     */
    private void checkRestart()
    {
        if (isTouchingFloor()){
            ComputerScoreField cs = getWorld().getObjects(ComputerScoreField.class).get(0);
            PingWorld pw = (PingWorld) getWorld();
            if (cs.getScore() < 9){
                cs.scoreUp();
                LevelClass lvl = getWorld().getObjects(LevelClass.class).get(0);
                lvl.levelReset();
                setLocation(pw.getWidth() / 2, pw.getHeight() / 2);
                speed = 2;
                counter = 0;
                Greenfoot.delay(200);
            }
            else{
                cs.scoreUp();
                Greenfoot.delay(200);
                GameOverWorld gameOverWorld = new GameOverWorld();
                Greenfoot.setWorld(gameOverWorld);
            }    
        }
        
        if (isTouchingCeiling()){
            PlayerScoreField ps = getWorld().getObjects(PlayerScoreField.class).get(0);
            PingWorld pw = (PingWorld) getWorld();
            if (ps.getScore() < 9){
                ps.scoreUp();
                LevelClass lvl = getWorld().getObjects(LevelClass.class).get(0);
                lvl.levelReset();
                setLocation(pw.getWidth() / 2, pw.getHeight() / 2);
                speed = 2;
                counter = 0;
                Greenfoot.delay(200);
            }
            else{
                ps.scoreUp();
                Greenfoot.delay(200);
                GameOverWorld gameOverWorld = new GameOverWorld();
                Greenfoot.setWorld(gameOverWorld);
            }
        }
    }

    /**
     * Bounces the ball back from a vertical surface.
     */
    private void revertHorizontally(int distance)
    {
        int randomness = Greenfoot.getRandomNumber(BOUNCE_DEVIANCE_MAX)- BOUNCE_DEVIANCE_MAX / 2;
        setRotation((180 - getRotation()+ randomness + 360) % 360);
        move(distance);
        hasBouncedHorizontally = true;
    }
    
    private void revertHorizontally()
    {
        int randomness = Greenfoot.getRandomNumber(BOUNCE_DEVIANCE_MAX)- BOUNCE_DEVIANCE_MAX / 2;
        setRotation((180 - getRotation()+ randomness + 360) % 360);
        hasBouncedHorizontally = true;
    }

    /**
     * Bounces the bal back from a horizontal surface.
     */
    private void revertVertically(int distance)
    {
        int randomness = Greenfoot.getRandomNumber(BOUNCE_DEVIANCE_MAX)- BOUNCE_DEVIANCE_MAX / 2;
        setRotation((360 - getRotation()+ randomness + 360) % 360);
        move(distance);
        hasBouncedVertically = true;
    }
    
    private void revertVertically()
    {
        int randomness = Greenfoot.getRandomNumber(BOUNCE_DEVIANCE_MAX)- BOUNCE_DEVIANCE_MAX / 2;
        setRotation((360 - getRotation()+ randomness + 360) % 360);
        hasBouncedVertically = true;
    }

    /**
     * Initialize the ball settings.
     */
    private void init()
    {
        speed = 2;
        delay = DELAY_TIME;
        hasBouncedHorizontally = false;
        hasBouncedVertically = false;
        setRotation(Greenfoot.getRandomNumber(STARTING_ANGLE_WIDTH)+STARTING_ANGLE_WIDTH/2);
    }
    
    public void hitPaddle(){
        Paddle paddle = getWorld().getObjects(Paddle.class).get(0);
        int distance = paddle.getHypotenuse();
        if (intersects(paddle)){
            
            counterController();
            
            if(getY() <= paddle.getY()){
                Greenfoot.playSound("paddle_sound.wav");
                if(getX() < paddle.getX() - paddle.getImage().getWidth() / 4 || getX() > paddle.getX() + paddle.getImage().getWidth() / 4){
                    int direction = r.nextInt(140) + 200;
                    setRotation(direction);
                    move(distance);
                }
                else{
                    //setLocation(getX(), getY() - 46);
                    revertVertically(distance);
                }
                
            }
            else{
                Greenfoot.playSound("paddle_sound.wav");
                revertHorizontally(distance);
            }
        }
    }
    
    public void counterController(){
        if (counter < 9){
            counter++;
        }
        else{
            speed += 2;
            LevelClass lvl = getWorld().getObjects(LevelClass.class).get(0);
            lvl.levelUpdator();
            counter = 0;
        }
    }
    
    public void hitSecondPaddle(){
        SecondPaddle secondPaddle = getWorld().getObjects(SecondPaddle.class).get(0);
        int distance = secondPaddle.getHypotenuse();
        if (intersects(secondPaddle)){
            if (getY() >= secondPaddle.getY()){
                if (getX() >= secondPaddle.getX() + secondPaddle.getImage().getWidth() / 4){
                    int direction = r.nextInt(136 - 45) + 45;
                    setRotation(direction);
                    move(distance);
                }
                else if (getX() <= secondPaddle.getX() - secondPaddle.getImage().getWidth() / 4){
                    int direction = r.nextInt(136 - 45) + 45;
                    setRotation(direction);
                    move(distance);
                }
                else{
                    //setLocation(getX(), getY() + BALL_SIZE / 2);
                    revertVertically(distance);
                }
            }
            else {
                ignoreIntersections = true;
                ignoreCounter = 150;
            }
            
    }
    }

    public int getBallSize(){
        return this.BALL_SIZE;
    }
    
    public void hitComputerPaddle(){
        ComputerPaddle cp = getWorld().getObjects(ComputerPaddle.class).get(0);
        int distance = cp.getHypotenuse();
        if (intersects(cp)){
            if (getY() <= cp.getY()){
                if (getX() <= cp.getX() - cp.getImage().getWidth() / 4 || getX() >= cp.getX() + cp.getImage().getWidth() / 4){
                    int direction = r.nextInt(100) - 145;
                    setRotation(direction);
                    move(distance);
                }
                else{
                    revertVertically(distance);
                }
            }
            else{
                revertVertically(distance);
            }
        }
    }
}

