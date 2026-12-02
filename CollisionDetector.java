public class CollisionDetector {
    private CollisionDetector(){

    }
    public enum CollisionType {
        NONE,HORIZONTALLY,VERTICALLY
    }
    public static CollisionType didTheseTwoCollide(Ball ball,Brick brick){
        if (brick.isItDestroyed()) return CollisionType.NONE;
        
        double ballRight=ball.getX()+(2*ball.getRadius());
        double brickLeft=brick.getBrickX();
        double ballLeft=ball.getX();
        double brickRight=brick.getBrickX()+brick.getWidth();
        double ballBottom=ball.getY()+(2*ball.getRadius());
        double brickTop=brick.getBrickY();
        double ballTop=ball.getY();
        double brickBottom=brick.getBrickY()+brick.getHeight();
        boolean didCollide= (ballRight > brickLeft) &&
                (ballLeft < brickRight) &&
                (ballBottom > brickTop) &&
                (ballTop < brickBottom);
        if (!didCollide){
            return CollisionType.NONE;
        }
        if (ball.getVx()==0){
            return CollisionType.VERTICALLY;
        }else if(ball.getVy()==0){
            return CollisionType.HORIZONTALLY;
        }
        if (isItVerticalCOllision(Math.min(ballRight - brickLeft, brickRight - ballLeft), Math.min(ballBottom - brickTop, brickBottom - ballTop))) return CollisionType.VERTICALLY;
        else return CollisionType.HORIZONTALLY;
    }
    private static boolean isItVerticalCOllision(double overlapX,double overlapY){
        return (overlapX < overlapY) ? false : true;
    }
    public static boolean didTheseTwoCollide(Ball ball,Paddle paddle){
        double ballRight=ball.getX()+(2*ball.getRadius());
        double paddleLeft=paddle.getX();
        double ballLeft=ball.getX();
        double paddleRight=paddle.getX()+paddle.getWidth();
        double ballBottom=ball.getY()+(2*ball.getRadius());
        double paddleTop=paddle.getY();
        double ballTop=ball.getY();
        double paddleBottom=paddle.getY()+paddle.getHeight();
        return (ballRight > paddleLeft) &&
                (ballLeft < paddleRight) &&
                (ballBottom > paddleTop) &&
                (ballTop < paddleBottom);
        
    }
    public static boolean didTheBallHitTheWallHorizantally(Ball ball){
        return !(ball.getX()+2*ball.getRadius()<=Constants.canvasWidth && ball.getX()>0);
    }
    public static boolean didTheBallHitTheWallVertically(Ball ball){
        return !(ball.getY()>Constants.headingBarHeight);
    }
}
