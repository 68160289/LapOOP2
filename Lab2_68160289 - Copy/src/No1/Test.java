package No1;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        Point p1 = new Point(1, 1);
        Point p2 = new Point(5, 5);

        System.out.println(p1.toString());
        System.out.println(p2.toString());

        Line lineA = new Line(p1,p2);

        System.out.println(lineA.toString());
        System.out.printf("Distance %.2f\n",lineA.distance());

        p1.setLocation(2,2);
        System.out.println(lineA.toString());
        System.out.printf("Distance %.2f\n",lineA.distance());

        Line lineB = new Line(2,3,2,5);
        System.out.println(lineB.toString());
        System.out.printf("Distance %.2f\n",lineB.distance());

        System.out.println("Input start x,y");
        int xStart = kb.nextInt();
        int yStart = kb.nextInt();
        System.out.println("Input end x,y");
        int xEnd = kb.nextInt();
        int yEnd = kb.nextInt();

        Line lineC = new Line(xStart,yStart,xEnd,yEnd);
        System.out.println(lineC.toString());
        System.out.printf("Distance %.2f\n",lineC.distance());

        double Longest = lineA.distance();
        if (lineA.distance() > lineB.distance() && lineA.distance() > lineC.distance()){
            System.out.println("Longest line is LineA");
        }else if (lineB.distance() > lineA.distance() && lineB.distance() > lineC.distance()) {
            System.out.println("Longest line is LineB");
        }else if (lineC.distance() > lineA.distance() && lineC.distance() > lineB.distance()){
                System.out.println("Longest line is LineC");
        }
    }
}
