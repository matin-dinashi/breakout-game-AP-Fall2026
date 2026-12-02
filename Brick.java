import java.awt.Color;

public class Brick {
    private double x;
    private double y;
    private boolean isItDestroyed;
    private double width;
    private double height;
    public Brick(double x,double y,double width,double height){
        this.width=width;
        this.height=height;
        this.isItDestroyed=false;
        this.x=x;
        this.y=y;
    }
    public void hit(){
        this.isItDestroyed=true;
    }
    public double getBrickX() {
        return this.x;
    }
    public double getBrickY() {
        return this.y;
    }
    public boolean isItDestroyed() {
        return isItDestroyed;
    }
    public double getHeight() {
        return height;
    }
    public double getWidth() {
        return width;
    }
}
