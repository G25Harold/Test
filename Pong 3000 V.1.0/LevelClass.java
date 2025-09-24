import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class LevelClass here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class LevelClass extends Actor
{
    private GreenfootImage img;
    private int level = 0;
    public LevelClass(){
        this.img= new GreenfootImage(70, 30);
        img.setColor(Color.BLACK);
        img.fill();
        img.setColor(Color.WHITE);
        levelUpdator();
        setImage(img);
    }
    
    public void levelUpdator(){
        level++;
        img.clear();
        img.drawString("Level: " + level, 10, 10);
    }
    
    public void levelReset(){
        level = 1;
        img.clear();
        img.drawString("Level: " + level, 10, 10);
    }
    
    public int getLevel(){
        return level;
    }
}
