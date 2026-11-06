public class Ball {
    private double raduis;
    private double x;
    private double y;
    private double vx;
    private double vy;
    public Ball(double raduis,double x,double y,double vx,double vy){
        this.raduis=raduis;
        this.x=x;
        this.y=y;
        this.vx=vx;
        this.vy=vy;
    }
    public void move(double vx,double vy){
        this.x+=vx;
        this.y+=vy;
    }
    public void hitThePattle(){

    }
    public void hitBrick(){

    }
    public void goBackInX(){
        this.vx=-this.vx;
    }
    public void goBackInY(){
        this.vy=-this.vy;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getRaduis() {
        return raduis;
    }
    public double getVx() {
        return vx;
    }
    public double getVy() {
        return vy;
    }
}
