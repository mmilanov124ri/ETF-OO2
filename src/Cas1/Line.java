package Cas1;

// A -> B
// static A
// static B
// non static A
// constructor A
// non static B
// constructor


public abstract class Line {
    private int id = ++poslId;
    private static int poslId = 0;

    public Line() {}

    public abstract double length();

    public abstract char type();



    @Override
    public String toString() {
        return "" + type() + id;
    }
}

