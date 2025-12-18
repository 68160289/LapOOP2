package No1;

public class Line {
    Point start;
    Point end;

    Line(){
        start = new Point();
        end = new Point();
    }

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    Line (int xStart , int yStart , int xEnd, int yEnd){
        start = new Point(xStart,yStart);
        end = new Point(xEnd,yEnd);
    }

    public void setStartPoint(Point start) {
        this.start = start;
    }

    public void setEndPoint(Point end) {
        this.end = end;
    }

    Point getStartPoint(){
        return start;
    }
    Point getEndPoint(){
        return  end;
    }

    double distance(){
        double result = Math.sqrt(Math.pow(end.getX() - start.getX(),2)+Math.pow(end.getY() - start.getY(),2));
        return result;
    }

    @Override
    public String toString() {
        return "Line[" + "start=" + start + ", end=" + end + ']';
    }
}

