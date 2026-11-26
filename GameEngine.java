public class GameEngine {
    private Ball ball=new Ball(Constants.ballRadius, Constants.canvasWidth/2-Constants.ballRadius, Constants.paddleYPos-2*Constants.ballRadius, 0, 0);
    private Paddle paddle=new Paddle((Constants.canvasWidth-Constants.paddleWidth)/2.0, Constants.paddleYPos, Constants.paddleHeight, Constants.paddleWidth);
    private Brick[][] bricks=new Brick[Constants.gridRows][Constants.gridColumns];
    private InMemoryScoreStorage recordStorage=new InMemoryScoreStorage();

    public enum GameState {
    READY,
    RUNNING,
    PAUSED,
    GAME_OVER,
    VICTORY
    }
    private GameState gameState;
    public GameEngine(){
        gameState=GameState.READY;
        createAFreshGrid();
    }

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
}
