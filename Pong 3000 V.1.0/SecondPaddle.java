import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.*;
/**
 * Write a description of class SecondPaddle here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SecondPaddle extends SmoothMover
{
    private int width;
    private int height;
    private int hypotenuse;
    
    public SecondPaddle(){
        Random r = new Random();
        this.width = r.nextInt(101 - 20) + 20;
        this.height = r.nextInt(21 - 5) + 5;
        this.hypotenuse = (int) Math.round(Math.sqrt(Math.pow(width / 2, 2) + Math.pow(height / 2, 2)));
        createImage(height, width);
    }
    public void act()
    {
        checkReachingBounds();
        move(2);
    }
    
    private void createImage(int height, int width){
        GreenfootImage image = new GreenfootImage(width, height);
        image.setColor(Color.RED);
        image.fill();
        setImage(image);
    }
    
    public int getWidth(){
        return this.width;
    }
    
    public int getHeight(){
        return this.height;
    }
    
    /*public void checkReachingBounds(){
        if (getX() >= getWorld().getWidth() - this.width / 2){
            int bound = getWorld().getHeight() - 200;
            int x = this.width / 2;
            int y = Greenfoot.getRandomNumber(bound);
            setLocation(x, y);
        }
    }*/
    
    public void checkReachingBounds(){
        if(getX() >= getWorld().getWidth() - 1){
            PingWorld pw = (PingWorld) getWorld();
            int bound = getWorld().getHeight() - 150;
            int y = Greenfoot.getRandomNumber(bound);
            pw.spawnSecondPaddle();
            pw.removeObject(this);
        }
    }
    
    public int getHypotenuse(){
        return this.hypotenuse;
    }
    
    
    
}
