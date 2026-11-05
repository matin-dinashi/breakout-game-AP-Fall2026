public class Brick {
    private double x;
    private double y;
    private String color;
    private boolean isItDestroyed;
    public Brick(double x,double y,String color){
        this.isItDestroyed=false;
        this.color=color;
        this.x=x;
        this.y=y;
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
}
