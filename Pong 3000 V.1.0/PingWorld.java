import greenfoot.*;

/**
 * The Ping World is where Balls and Paddles meet to play pong.
 * 
 * @author The teachers 
 * @version 1
 */
public class PingWorld extends World
{
    private static final int WORLD_WIDTH = 500;
    private static final int WORLD_HEIGHT = 700;

    /**
     * Constructor for objects of class PingWorld.
     */
    public PingWorld(boolean gameStarted)
    {
        
        super(WORLD_WIDTH, WORLD_HEIGHT, 1); 
        if (gameStarted)
        {
            GreenfootImage table_tennis_board = new GreenfootImage("table_tennis_board.jpg");
            setBackground(table_tennis_board);
            // Create a new world with WORLD_WIDTHxWORLD_HEIGHT cells with a cell size of 1x1 pixels.
            addObject(new ComputerScoreField(), getWidth() - 50, getHeight() / 2 - 50);
            addObject(new PlayerScoreField(), getWidth() - 50, getHeight() / 2 + 50);
            addObject(new LevelClass(), getWidth() - 60, getHeight() / 10);
            addObject(new Paddle(100, 20), 60, WORLD_HEIGHT - 50);
            addObject(new Ball(), WORLD_WIDTH/2, WORLD_HEIGHT/2);
            addObject(new ComputerPaddle(), WORLD_WIDTH / 2, WORLD_HEIGHT / 10);
            spawnSecondPaddle();
            
        }
        else
        {
            Greenfoot.setWorld(new IntroWorld());
        }
    }
    
    public void act(){
        if(getObjects(Ball.class).get(0) == null){
            addObject(new Ball(), WORLD_WIDTH/2, WORLD_HEIGHT/2);
            Greenfoot.delay(200);
        }
    }
    
    public void spawnSecondPaddle(){
        SecondPaddle secondPaddle= new SecondPaddle();
        int bound = getHeight() - 200;
        int x = secondPaddle.getWidth() / 2;
        int y = Greenfoot.getRandomNumber(bound);
        addObject(secondPaddle, x, y);
    }
    
    /*public void removeBall(){
        Greenfoot.delay(200);
        removeObject(getObjects(Ball.class).get(0));
        addObject(new Ball(), WORLD_WIDTH/2, WORLD_HEIGHT/2);
    }*/
    
    /*public void levelController(){
        level++;
        showText("Level: " + level, getWidth() - 60, getHeight() / 10);
    }
    
    public void levelController(int level){
        this.level = level;
        showText("Level: " + level, getWidth() - 60, getHeight() / 10);
    }*/

}
