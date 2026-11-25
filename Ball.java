public class Ball {
    private double radius;
    private double x;
    private double y;
    private double vx;
    private double vy;
    public Ball(double radius,double x,double y,double vx,double vy){
        this.radius=radius;
        this.x=x;
        this.y=y;
        this.vx=vx;
        this.vy=vy;
    }
    public void move(){
        this.x+=this.vx;
        this.y+=this.vy;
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
    public double getRadius() {
        return radius;
    }
    public double getVx() {
        return vx;
    }
    public double getVy() {
        return vy;
    }
    public void setVx(double vx) {
        this.vx = vx;
    }
    public void setVy(double vy) {
        this.vy = vy;
    }
    public void setX(double x) {
        this.x = x;
    }
    public void setY(double y) {
        this.y = y;
    }
}
