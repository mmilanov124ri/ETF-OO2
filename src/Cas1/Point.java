package Cas1;

public class Point {
    private int x;
    private int y;

    Point(){
        this(0,0);
    }

    Point(int x, int y){
        super();
        this.x = x;
        this.y = y;
    }

    public static void main(String[] args) {
        Point p = new Point(3,4);
        System.out.println(p);
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == this) return true;
        if(obj == null) return false;
        if(obj instanceof Point){
            Point p = (Point) obj;
            return p.x == this.x && p.y == this.y;
        }
        return false;
    }

    @Override
    public String toString(){
        return "("+x+","+y+")";
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
