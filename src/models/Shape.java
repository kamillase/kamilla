package models;

import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point){
        points.add(point);
    }
    // calculatePerimeter()
    public double calculatePerimeter(){
        double sum=0;

        for (int i=0 ; i<points.size();i++){
            sum+=points.get(i).distance(
                  points.get((i+1) % points.size()));

        }
        return sum;


    }
    // getAverageSide()
    public double getAverageSide(){
        return calculatePerimeter() / points.size();

    }
    // getLongestSide()
    public double getLongestSide(){
        double max=0;

        for (int i = 0; i < points.size(); i++){
            double d = points.get(i).distance(
                   points.get((i+1)% points.size()));
            if (d>max){
                max=d;

            }
        }
        return max;
    }
}
