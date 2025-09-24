import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameOverWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameOverWorld extends World
{
    private static final int WORLD_WIDTH = 500;
    private static final int WORLD_HEIGHT = 700;
    /**
     * Constructor for objects of class GameOverWorld.
     * 
     */
    public GameOverWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(WORLD_WIDTH, WORLD_HEIGHT, 1);
        Greenfoot.playSound("game_over_sound.wav");
        GreenfootImage background = new GreenfootImage("game_oover.jpg");
        background.scale(WORLD_WIDTH, WORLD_HEIGHT);
        setBackground(background);
        //addObject(new GameOverInfo(), WORLD_WIDTH / 2 - 25, WORLD_HEIGHT - 100);
        Greenfoot.playSound("game_over_sound.wav");
    }
    
    public void act(){
        if (Greenfoot.isKeyDown("enter")){
            Greenfoot.setWorld(new PingWorld(true));
        }
    }
    
    
}
