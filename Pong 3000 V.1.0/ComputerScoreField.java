import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ComputerScoreField here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ComputerScoreField extends Actor
{
    private int score = 0;
    public ComputerScoreField(){
        GreenfootImage img = new GreenfootImage(score + ".jpg");
        img.scale(50, 50);
        setImage(img);
    }
    
    public void scoreUp(){
        score++;
        GreenfootImage img = new GreenfootImage(score + ".jpg");
        img.scale(50, 70);
        setImage(img);
    }
    
    public int getScore(){
        return score;
    }
}
