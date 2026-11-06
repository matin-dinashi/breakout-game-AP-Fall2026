public class CollisionDetector {
    private CollisionDetector(){

    }
    public static boolean[] didTheseTwoCollide(Ball ball,Brick brick){
        if (brick.isItDestroyed()) return new boolean[] {false,false};
        
        double ballRight=ball.getX()+(2*ball.getRaduis());
        double brickLeft=brick.getBrickX();
        double ballLeft=ball.getX();
        double brickRight=brick.getBrickX()+brick.getWidth();
        double ballBottom=ball.getY()+(2*ball.getRaduis());
        double brickTop=brick.getBrickY();
        double ballTop=ball.getY();
        double brickBottom=brick.getBrickY()+brick.getHeight();
        boolean didCollide= (ballRight > brickLeft) &&
                (ballLeft < brickRight) &&
                (ballBottom > brickTop) &&
                (ballTop < brickBottom);
        if (!didCollide){
            return new boolean[] {false,false};
        }
        return new boolean[] {true,isItVerticalCOllision(Math.min(ballRight - brickLeft, brickRight - ballLeft), Math.min(ballBottom - brickTop, brickBottom - ballTop))};
    }
    private static boolean isItVerticalCOllision(double overlapX,double overlapY){
        return (overlapX < overlapY) ? false : true;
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
