import java.awt.Color;
import java.awt.Font;
import acm.graphics.*;

public class BreakOutCanvas extends GCanvas{
    private GRect paddleRect=new GRect((Constants.canvasWidth-Constants.paddleWidth)/2.0, Constants.paddleYPos,Constants.paddleWidth,Constants.paddleHeight);
    private GOval ballOval=new GOval(Constants.canvasWidth/2.0-Constants.ballRadius, Constants.paddleYPos-2*Constants.ballRadius,2*Constants.ballRadius,2*Constants.ballRadius);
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
            GOval heart = new GOval(startX + i * (Constants.heartsDiameter + Constants.heatsGap), startY, Constants.heartsDiameter, Constants.heartsDiameter);
            heart.setFilled(true);
            if (i < lives) {
                heart.setFillColor(Color.RED);
                heart.setColor(Color.WHITE);
            } else {
                heart.setFillColor(Color.pink);
                heart.setColor(Color.GRAY);
            }
            add(heart);
        }

        paddleRect.setFilled(true);
        paddleRect.setColor(Color.WHITE);
        
        ballOval.setFilled(true);
        ballOval.setFillColor(Color.RED);
        ballOval.setColor(Color.RED);
        add(ballOval);
        add(paddleRect);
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
    public static Color decideTheColor(int row){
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
