import greenfoot.*;

/**
 * Write a description of class IntroWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class IntroWorld extends World
{
    private static final int WORLD_WIDTH = 500;
    private static final int WORLD_HEIGHT = 700;

    /**
     * Constructor for objects of class IntroWorld.
     */
    public IntroWorld()
    {
        super(WORLD_WIDTH, WORLD_HEIGHT, 1); 
        GreenfootImage background = new GreenfootImage("intro_pong.jpg");
        background.scale(WORLD_WIDTH, WORLD_HEIGHT);
        setBackground(background);
        /*background.drawString("Welcome dear user, we are glad to see you here!", WORLD_WIDTH / 2 - 150, WORLD_HEIGHT / 2);
        background.drawString("For more information you can read the instructions below", WORLD_WIDTH / 2 - 150, (WORLD_HEIGHT / 2) + 50);
        background.drawString("As soon as you press <enter> a Pong game will start", WORLD_WIDTH / 2 - 150, WORLD_HEIGHT / 2 + 100);
        background.drawString("You have your own paddle that you can manage", WORLD_WIDTH / 2 - 150, WORLD_HEIGHT / 2 + 150);
        background.drawString("If you press <left> your paddle will move to the left", WORLD_WIDTH / 2 - 150, WORLD_HEIGHT / 2 + 200);
        background.drawString("If you press <right> your paddle will move to the right", WORLD_WIDTH / 2 - 150, WORLD_HEIGHT / 2 + 250);
        background.drawString("Wish you a good game)))", WORLD_WIDTH / 2 - 100, WORLD_HEIGHT / 2 + 300);
        
        //background.drawString("Intro world. Hit <enter> to start game...", WORLD_WIDTH / 2 - 100, WORLD_HEIGHT / 2);
        //For more information you can read the instructions below*/
    }
    
    public void act()
    {
        String key = Greenfoot.getKey();
        if (key != null && key.equals("enter"))
        {
            Greenfoot.setWorld(new PingWorld(true));
        }
    }
    
}
