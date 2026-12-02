import java.awt.Color;
import java.awt.Font;
import acm.graphics.*;

public class BreakOutCanvas extends GCanvas{
    private GRect paddleRect=new GRect((Constants.canvasWidth-Constants.paddleWidth)/2.0, Constants.paddleYPos,Constants.paddleWidth,Constants.paddleHeight);
    private GOval ballOval=new GOval(Constants.canvasWidth/2.0-Constants.ballRadius, Constants.paddleYPos-2*Constants.ballRadius,2*Constants.ballRadius,2*Constants.ballRadius);
    private GRect headingBar = new GRect(0, 0, Constants.canvasWidth, Constants.headingBarHeight);
    private GLabel scoreLabel = new GLabel("Current Score: 0");
    private GLabel recordLabel = new GLabel("Highest Score: 0");
    private GRect[][] brickRects=new GRect[Constants.gridRows][Constants.gridColumns];
    private GLabel gameStatLabel=new GLabel("");
    private GOval[] hearts = new GOval[Constants.howManyChances];

    public BreakOutCanvas(int lives, int score, int record){
        //ساخت خود کنواس
        setSize((int) Constants.canvasWidth,(int) Constants.canvasHeight);
        setBackground(Color.darkGray);

        //ساخت نوار بالا
        headingBar.setFilled(true);
        headingBar.setFillColor(Color.blue);
        add(headingBar);

        //ساخت تابلوی امتیاز فعلی و رکورد
        scoreLabel.setLabel("Current Score: 0000");
        scoreLabel.setColor(Color.WHITE);
        scoreLabel.setLocation(Constants.scoreBoardMargin, (Constants.headingBarHeight + scoreLabel.getAscent()) / 2.0);
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, Constants.fontSizeForScoringBoard));
        add(scoreLabel);

        recordLabel.setLabel("Highest Score: "+record);
        recordLabel.setColor(Color.WHITE);
        recordLabel.setFont(new Font("SansSerif", Font.BOLD, Constants.fontSizeForScoringBoard));
        recordLabel.setLocation(2*Constants.scoreBoardMargin+scoreLabel.getWidth(), (Constants.headingBarHeight + recordLabel.getAscent()) / 2.0);
        add(recordLabel);

        //ساخت تعداد جون های باقیمونده
        double startX = Constants.canvasWidth - Constants.scoreBoardMargin - (Constants.howManyChances * (Constants.heartsDiameter + Constants.heatsGap));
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
            hearts[i]=heart;
            add(heart);
        }
        //رنگ دادن و اضافه کردن سکو و توپ
        paddleRect.setFilled(true);
        paddleRect.setColor(Color.WHITE);

        ballOval.setFilled(true);
        ballOval.setFillColor(Color.RED);
        ballOval.setColor(Color.RED);
        add(ballOval);
        add(paddleRect);

        drawTheGrid();

        gameStatLabel.setFont(new Font("SansSerif", Font.BOLD, Constants.fotSizeForGameStateMessage));
        gameStatLabel.setColor(Color.WHITE);
        add(gameStatLabel);
    }
    private void drawTheGrid() {
    double totalGridWidth = (Constants.gridColumns*Constants.brickWidth)+((Constants.gridColumns-1)*Constants.gridGaps);
    double startX=(Constants.canvasWidth-totalGridWidth)/2.0;
    double startY=Constants.headingBarHeight+Constants.gridMarginFromTop;

    for (int i = 0; i < brickRects.length; i++) {
        for (int j = 0; j < brickRects[0].length; j++) {
            double x = startX + j * (Constants.brickWidth + Constants.gridGaps);
            double y = startY + i * (Constants.brickHeight + Constants.gridGaps);

            brickRects[i][j] = new GRect(x, y, Constants.brickWidth, Constants.brickHeight);
            brickRects[i][j].setFilled(true);
            brickRects[i][j].setFillColor(decideTheColor(i));
            brickRects[i][j].setColor(Color.BLACK);
            add(brickRects[i][j]);
        }
    }
}
    private static Color decideTheColor(int row){
        switch (row%(Constants.numberOfDifferentColorsForBricks)) {
            case 0: return Color.RED;
            case 1: return Color.BLUE;
            case 2: return Color.GREEN;
            case 3: return Color.YELLOW;
            case 4: return Color.ORANGE;
            default: return Color.GRAY;
        }
    }
    public void updateView(Paddle paddle, Ball ball,Brick[][] bricks,int heartsCount, int score, int record,GameState gameState){
        ballOval.setLocation(ball.getX(), ball.getY());
        paddleRect.setLocation(paddle.getX(),paddle.getY());
        scoreLabel.setLabel("Current Score: "+score);
        recordLabel.setLabel("Highest Score: "+Math.max(record,score));

        for (int i=0;i<bricks.length;i++){
            for (int j=0;j<bricks[0].length;j++){
                if (bricks[i][j]!=null) brickRects[i][j].setVisible(!bricks[i][j].isItDestroyed());
            }
        }

        for (int i = 0; i < Constants.howManyChances; i++) {
            if (i < heartsCount) {
                hearts[i].setFillColor(Color.RED);
                hearts[i].setColor(Color.WHITE);
            } else {
                hearts[i].setFillColor(Color.PINK);
                hearts[i].setColor(Color.GRAY);
            }
        }
        if (gameState==GameState.RUNNING) gameStatLabel.setLabel("");
        else{
            switch (gameState) {
                case READY:
                    gameStatLabel.setLabel("Press space button to start.");
                    break;
                case PAUSED:
                    gameStatLabel.setLabel("the game is paused. press P to countinue.");
                    break;
                case GAME_OVER:
                    gameStatLabel.setLabel("GAME OVER. press R to play again.");
                    break;
                case VICTORY:
                    gameStatLabel.setLabel("VICTORY! press R to play again.");
                    break;
                default:
                    break;
            }
        }
        gameStatLabel.setLocation(
        (Constants.canvasWidth - gameStatLabel.getWidth()) / 2.0,(Constants.canvasHeight + gameStatLabel.getAscent()) / 2.0);
    }
}
