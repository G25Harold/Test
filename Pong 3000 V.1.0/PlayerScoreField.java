import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class PlayerScoreField here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PlayerScoreField extends Actor
{
    private int score = 0;
    public PlayerScoreField(){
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
