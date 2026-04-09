package Cas1;

public class Polygon extends OpenPolyLine{

    public Polygon(int cap){
        super(cap);
    }

    @Override
    public double length(){
        double l = super.length();
        l += Point.distance(points[0],points[free-1]);
        return l;
    }

    public static void main(String[] args) {
    Polygon line = new Polygon(3);
    line.add(0,0);
    line.add(3,4);
    line.add(0,0);
    line.add(6,0);
    line.add(5,5);
    System.out.println(line.toString());
    System.out.println(line.length());
    }

}
