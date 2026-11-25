import java.awt.Color;
import java.awt.Font;
import acm.graphics.*;

public class BreakOutCanvas extends GCanvas{
    private Paddle paddle;
    private Ball ball;
    private Brick[][] bricks=new Brick[Constants.gridRows][Constants.gridColumns];

    public BreakOutCanvas(int lives, int score, int record){
        //ساخت خود کنواس
        setSize((int) Constants.canvasWidth,(int) Constants.canvasHeight);
        setBackground(Color.darkGray);
        //ساخت نوار بالا
        GRect headingBar = new GRect(0, 0, Constants.canvasWidth, Constants.headingBarHeight);
        headingBar.setFilled(true);
        headingBar.setFillColor(Color.blue);
        add(headingBar);
        //ساخت تابلوی امتیاز فعلی و رکورد
        GLabel scoreLabel = new GLabel("Current Score: " + score);
        scoreLabel.setColor(Color.WHITE);
        scoreLabel.setLocation(20, (Constants.headingBarHeight + scoreLabel.getAscent()) / 2.0 - 2);
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(scoreLabel);

        GLabel recordLabel = new GLabel("Highest Score: " + record);
        recordLabel.setColor(Color.WHITE);
        recordLabel.setLocation(40+scoreLabel.getWidth(), (Constants.headingBarHeight + recordLabel.getAscent()) / 2.0 - 2);
        recordLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(recordLabel);

        //ساخت تعداد جون های باقیمونده
        double startX = Constants.canvasWidth - 25 - (Constants.howManyChances * (Constants.heartsDiameter + Constants.heatsGap));
        double startY = (Constants.headingBarHeight - Constants.heartsDiameter) / 2.0;

        for (int i = 0; i < Constants.howManyChances; i++) {
            GOval lifeIcon = new GOval(startX + i * (Constants.heartsDiameter + Constants.heatsGap), startY, Constants.heartsDiameter, Constants.heartsDiameter);
            lifeIcon.setFilled(true);
            if (i < lives) {
                lifeIcon.setFillColor(new Color(235, 75, 95));
                lifeIcon.setColor(Color.WHITE);
            } else {
                lifeIcon.setFillColor(new Color(55, 60, 70));
                lifeIcon.setColor(Color.GRAY);
            }
            add(lifeIcon);
        }

        //Creating the intital instances of Bricks, the Paddle and the Ball.
        createAFreshGrid();
        drawTheGrid(bricks);
    }
    public void createAFreshGrid(){
        double startX = (Constants.canvasWidth-((Constants.gridColumns-1)*(Constants.gridGaps)+(Constants.gridColumns * Constants.brickWidth)))/2.0;
        double startY = Constants.headingBarHeight+50;

        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[0].length; j++) {
                double x = startX + j * (Constants.brickWidth + Constants.gridGaps);
                double y = startY + i * (Constants.brickHeight + Constants.gridGaps);
                
                bricks[i][j] = new Brick(x, y, "RED", Constants.brickWidth, Constants.brickHeight);
            }
        }
    }
    public void drawTheGrid(Brick[][] bricks) {
        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[0].length; j++) {
                Brick brick = bricks[i][j];
                if (brick != null && !brick.isItDestroyed()) {
                    GRect brickRect = new GRect(brick.getBrickX(), brick.getBrickY(), brick.getWidth(), brick.getHeight());
                    brickRect.setFilled(true);
                    brickRect.setFillColor(decideTheColor(i));
                    brickRect.setColor(Color.BLACK);
                    add(brickRect);
                }
            }
        }
    }
    private Color decideTheColor(int row){
        switch (row%5) {
            case 0: return Color.RED;
            case 1: return Color.BLUE;
            case 2: return Color.GREEN;
            case 3: return Color.YELLOW;
            case 4: return Color.ORANGE;
            default: return Color.GRAY;
        }
    }

}
