import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ComputerPaddle here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ComputerPaddle extends SmoothMover
{
    private int width = 100;
    private int height = 20;
    private int hypotenuse;
    private double speed = 1.4;
    public ComputerPaddle(){
        this.hypotenuse = (int) Math.round(Math.sqrt(Math.pow(width / 2, 2) + Math.pow(height / 2, 2)));
        createImage();
    }
    
    public void createImage(){
        GreenfootImage image = new GreenfootImage("hor_blue_bx.png");
        image.scale(width, height);
        setImage(image);
    }
    
    public void act()
    {
        Ball ball = getWorld().getObjects(Ball.class).get(0);
        if (checkBallCoordinate(ball)){
            checkBall(ball);   
        }
        else {
            moveToTheMiddle();
        }
    }
    
    public boolean checkBallCoordinate(Ball ball){
        return ball.getY() <= getY() + 300;
    }
    
    public void moveToTheMiddle(){
        if (getX() != getWorld().getWidth() / 2){
            turnTowards(getWorld().getWidth() / 2, getY());
            move(0.3);
        }
        
    }
    
    public void checkBall(Ball ball){
            
            LevelClass lvl = getWorld().getObjects(LevelClass.class).get(0);
            if (lvl.getLevel() == 1){
                /*if(ball.getX() <= getX() + 20){
                    turnTowards(ball.getX(), getY());
                    move(0.2);
                }
                else if (ball.getX() <= getX() - 20){
                    turnTowards(ball.getX(), getY());
                    move(0.2);
                }
                else{
                    turnTowards(ball.getX(), getY());
                    move(speed);
                }*/
                turnTowards(ball.getX(), getY());
                move(speed);
            }
            else{
                turnTowards(ball.getX(), getY());
                move(speed + lvl.getLevel() / 2.5);
            }
            
            
        }
    
    public int getHypotenuse(){
        return this.hypotenuse;
    }
    
}

