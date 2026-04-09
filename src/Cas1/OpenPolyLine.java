package Cas1;

import java.util.Arrays;

public class OpenPolyLine extends Line{
    protected Point[] points;
    protected int free;

    public OpenPolyLine(int cap){
        points = new Point[cap];
    }

    public double length(){
        double l = 0;
        for(int i = 0; i < points.length; i++){
            l += Point.distance(points[i], points[(i+1)%points.length]);
        }
        return l;
    }

    @Override
    public char type() {
        return 0;
    }

    public void add(int x,int y){
        if (free == points.length) return;
        Point point = new Point(x,y);
        for (int i = 0; i <free; i++){
            if(points[i].equals(point)) return;
        }
        points[free++] = point;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == this) return true;
        if(obj == null) return false;
        if(obj instanceof OpenPolyLine){
            OpenPolyLine tmp = (OpenPolyLine) obj;
            if (this.free != tmp.free) return false;
            return Arrays.equals(this.points, tmp.points);
        }
        return false;
    }

    @Override
    public String toString() {
        return Arrays.toString(points);
    }

    public static void main(String[] args) {
        OpenPolyLine line = new OpenPolyLine(3);
        line.add(0,0);
        line.add(3,4);
        line.add(0,0);
        line.add(6,0);
        line.add(5,5);
        System.out.println(line.toString());
        System.out.println(line.length());
        OpenPolyLine line2 = new OpenPolyLine(3);
        line2.add(0,0);
        line2.add(3,4);
        line2.add(6,0);
        System.out.println(line2.equals(line));
        System.out.println(line2.toString());
        System.out.println(line2.length());
    }
}
