import java.awt.RenderingHints.Key;
import java.awt.event.KeyEvent;
import acm.graphics.GCanvas;
import acm.program.GraphicsProgram;

public class GameEngine extends GraphicsProgram{

    public static final int APPLICATION_WIDTH = (int) Constants.canvasWidth;
    public static final int APPLICATION_HEIGHT = (int) Constants.canvasHeight;

    private Ball ball=new Ball(Constants.ballRadius, Constants.canvasWidth/2-Constants.ballRadius, Constants.paddleYPos-2*Constants.ballRadius, 0, 0);
    private Paddle paddle=new Paddle((Constants.canvasWidth-Constants.paddleWidth)/2.0, Constants.paddleYPos, Constants.paddleHeight, Constants.paddleWidth);
    private Brick[][] bricks=new Brick[Constants.gridRows][Constants.gridColumns];
    private InMemoryScoreStorage recordStorage=new InMemoryScoreStorage();
    private BreakOutCanvas canvas;

    private int score=0;
    private int lives=Constants.howManyChances;
    public enum GameState {
    READY,
    RUNNING,
    PAUSED,
    GAME_OVER,
    VICTORY
    }
    private GameState gameState;

    private int numberOfRemainigBricks=Constants.gridColumns*Constants.gridRows;

    public void createAFreshGrid(){
        double startX = (Constants.canvasWidth-((Constants.gridColumns-1)*(Constants.gridGaps)+(Constants.gridColumns * Constants.brickWidth)))/2.0;
        double startY = Constants.headingBarHeight+Constants.gridMarginFromTop;

        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[0].length; j++) {
                double x = startX + j * (Constants.brickWidth + Constants.gridGaps);
                double y = startY + i * (Constants.brickHeight + Constants.gridGaps);
                bricks[i][j] = new Brick(x, y, BreakOutCanvas.decideTheColor(i).toString(), Constants.brickWidth, Constants.brickHeight);
            }
        }
    }
    public static void main(String[] args) {
        new GameEngine().start(args);
    }
    @Override
    public void init() {
        gameState=GameState.READY;
        createAFreshGrid();
        remove(getGCanvas());
        canvas =new BreakOutCanvas(Constants.howManyChances, score, recordStorage.loadHighScore());
        add(canvas);

        addKeyListeners();
        canvas.addKeyListener(this);
        canvas.setFocusable(true);
        canvas.requestFocus();
    }
    @Override
    public void run(){
        while (1==1) {
            if (gameState==GameState.RUNNING){
                if (CollisionDetector.didTheBallHitTheWallHorizantally(ball)) ball.setVx(-ball.getVx());
                if (CollisionDetector.didTheBallHitTheWallVertically(ball)) ball.setVy(-ball.getVy());
                if(CollisionDetector.didTheseTwoCollide(ball,paddle) && ball.getY()>0){
                    changeBallDirection();
                }
                if(ball.getY()+2*ball.getRadius()>=Constants.canvasHeight){
                    lives--;
                    ball.setX(paddle.getX()+paddle.getWidth()/2.0-ball.getRadius());
                    ball.setY(paddle.getY()-2*ball.getRadius());
                    if(lives==0) {
                        recordStorage.saveHighScore(score); 
                        gameState=GameState.GAME_OVER;
                        continue;
                    }else{
                        gameState=GameState.READY;
                    }
                }
                hitBrickAnalysis();
                ball.move();
                if(numberOfRemainigBricks==0){
                    recordStorage.saveHighScore(score);
                    gameState=GameState.VICTORY;
                }
            }
            canvas.updateView(paddle,ball,bricks,lives,score,recordStorage.loadHighScore(),gameState);
            pause(Constants.howMuchTimeToWaitAtEachIteration);
        }
    }
    @Override 
    public void keyPressed(KeyEvent e){
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                if(gameState==GameState.READY || gameState==GameState.RUNNING){
                    paddle.movePaddleToLeft(Constants.paddleSpeed);
                    if (gameState==GameState.READY){
                        ball.setX(paddle.getX()+(paddle.getWidth())/2.0-ball.getRadius());
                    }
                }
                break;
            case KeyEvent.VK_RIGHT:
                if(gameState==GameState.READY || gameState==GameState.RUNNING){
                    paddle.movePaddleToRight(Constants.paddleSpeed);
                    if (gameState==GameState.READY){
                        ball.setX(paddle.getX()+(paddle.getWidth())/2.0-ball.getRadius());
                    }
                }
                break;
            case KeyEvent.VK_SPACE:
                if(gameState==GameState.READY){
                    ball.setVx(0);
                    ball.setVy(-Constants.initialBallSpeed);
                    gameState=GameState.RUNNING;
                }
                break;
            case KeyEvent.VK_P:
                if(gameState==GameState.RUNNING) gameState=GameState.PAUSED;
                else if(gameState==GameState.PAUSED) gameState=GameState.RUNNING;
                break;
            case KeyEvent.VK_R:
                resetTheGame();
                break;
            default:
                break;
        }
    }
    private void resetTheGame(){
        recordStorage.saveHighScore(score);
        gameState=GameState.READY;
        createAFreshGrid();
        score=0;
        paddle.setX((Constants.paddleXInterval[0]+Constants.paddleXInterval[1])/2.0);
        ball.setX(paddle.getX()+paddle.getWidth()/2.0-ball.getRadius());
        ball.setY(paddle.getY() - 2 * ball.getRadius());
        lives=Constants.howManyChances;
        numberOfRemainigBricks=Constants.gridColumns*Constants.gridRows;                   
    }
    private void changeBallDirection(){
        double deltaX=ball.getX()+ball.getRadius()-(paddle.getX()+paddle.getWidth()/2.0);
        double d=deltaX/(paddle.getWidth()/2.0);
        if (d>=0) d=Math.min(1, d);
        else d=Math.max(-1, d);
        double theta=Math.toRadians(60*d);
        double Vy=-Math.abs(Constants.initialBallSpeed*Math.cos(theta));
        double Vx=Constants.initialBallSpeed*Math.sin(theta);
        ball.setVx(Vx);
        ball.setVy(Vy);
        ball.setY(paddle.getY() - 2 * ball.getRadius());
    }
    private void hitBrickAnalysis(){
        
        for (int i=0;i<Constants.gridRows;i++){
            for (int j=0;j<Constants.gridColumns;j++){
                if (CollisionDetector.didTheseTwoCollide(ball, bricks[i][j])!=CollisionDetector.CollisionType.NONE)
                {
                    numberOfRemainigBricks--;
                    if(CollisionDetector.didTheseTwoCollide(ball, bricks[i][j])==CollisionDetector.CollisionType.VERTICALLY){
                        ball.setVy(-ball.getVy());
                    }
                    else{
                        ball.setVx(-ball.getVx());
                    }
                    if (!bricks[i][j].isItDestroyed()) bricks[i][j].hit();
                    score+=100;
                    return;
                }
            }
        }
    }
}
