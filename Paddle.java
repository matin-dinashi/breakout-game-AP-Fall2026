public class Paddle {
    private double x;
    private double y;
    private double height;
    private double width;
    public Paddle(double x, double y, double height, double width){
        this.x=x;
        this.y=y;
        this.height=height;
        this.width=width;
    }
    public void movePaddleToRight(double dx){
        if (!(x+dx+this.width<=Constants.paddleXInterval[1])){
            //move
        }
    }
    public void movePaddleToLeft(double dx){
        if (!(x-dx<=Constants.paddleXInterval[0])){
            //move
        }
    }
    public double getX() {
        return x;
    }
    public double getHeight() {
        return height;
    }
    public double getWidth() {
        return width;
    }
    public double getY() {
        return y;
    }
}
