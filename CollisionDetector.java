public class CollisionDetector {
    private CollisionDetector(){

    }
    public static int didTheseTwoCollide(Ball ball,Brick brick){
        double ballRight=ball.getX()+(2*ball.getRaduis());
        double brickLeft=brick.getBrickX();
        double ballLeft=ball.getX();
        double brickRight=brick.getBrickX()+Constants.brickWidth;
        double ballBottom=ball.getY()+(2*ball.getRaduis());
        double brickTop=brick.getBrickY();
        double ballTop=ball.getY();
        double brickBottom=brick.getBrickY()+Constants.brickHeight;
        boolean didCollide= (ballRight > brickLeft) &&
                (ballLeft < brickRight) &&
                (ballBottom > brickTop) &&
                (ballTop < brickBottom);
        if (!didCollide) return 0;
        
        double overlapX = Math.min(ballRight - brickLeft, brickRight - ballLeft);
        double overlapY = Math.min(ballBottom - brickTop, brickBottom - ballTop);

        return (overlapX < overlapY) ? 1 : 2;
        //0: No Collision, 1:Hoirzantal Collision 2:Vertical Collision
    }
    public static boolean didTheseTwoCollide(Ball ball,Paddle paddle){
        double ballRight=ball.getX()+(2*ball.getRaduis());
        double paddleLeft=paddle.getX();
        double ballLeft=ball.getX();
        double paddleRight=paddle.getX()+paddle.getWidth();
        double ballBottom=ball.getY()+(2*ball.getRaduis());
        double paddleTop=paddle.getY();
        double ballTop=ball.getY();
        double paddleBottom=paddle.getY()+paddle.getHeight();
        return (ballRight > paddleLeft) &&
                (ballLeft < paddleRight) &&
                (ballBottom > paddleTop) &&
                (ballTop < paddleBottom);
        
    }
}
