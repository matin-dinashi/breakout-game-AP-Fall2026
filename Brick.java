public class Brick {
    private double x;
    private double y;
    private String color;
    private boolean isItDestroyed;
    private double width;
    private double height;
    public Brick(double x,double y,String color,double width,double height){
        this.width=width;
        this.height=height;
        this.isItDestroyed=false;
        this.color=color;
        this.x=x;
        this.y=y;
    }
    public void gotHit(){
        this.isItDestroyed=true;
    }
    public double getBrickX() {
        return this.x;
    }
    public double getBrickY() {
        return this.y;
    }
    public String getColor() {
        return this.color;
    }
    public void destroyBrick(){
        this.isItDestroyed=true;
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
