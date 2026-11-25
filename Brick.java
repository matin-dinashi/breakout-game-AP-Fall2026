import java.awt.Color;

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
    public void hit(){
        this.isItDestroyed=true;
    }
    public double getBrickX() {
        return this.x;
    }
    public double getBrickY() {
        return this.y;
    }
    public Color getColor() {
        switch (this.color.toUpperCase()) {
            case "RED": return Color.RED;
            case "BLUE": return Color.BLUE;
            case "GREEN": return Color.GREEN;
            case "YELLOW": return Color.YELLOW;
            case "ORANGE": return Color.ORANGE;
            default: return Color.GRAY;
        }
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
