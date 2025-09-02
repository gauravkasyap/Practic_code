import java.awt.*;

public class springExr {
    private double xCoordinate;
    private double yCoordinate;
    public springExr(double xCoordinate, double yCoordinate) {
        this.xCoordinate=xCoordinate;
        this.yCoordinate=yCoordinate;
    }
    public double calculateDistance() {
        double distance = Math.sqrt(Math.pow(xCoordinate, 2) + Math.pow(yCoordinate, 2));
        return Math.round(distance * 100.0) / 100.0;
    }
    public double calculateDistance(springExr point) {
        double dx = this.xCoordinate - point.xCoordinate;
        double dy = this.yCoordinate - point.yCoordinate;
        double distance = Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
        return Math.round(distance * 100.0) / 100.0;
    }

    public double getxCoordinate() {
        return xCoordinate;
    }

    public void setxCoordinate(double xCoordinate) {
        this.xCoordinate = xCoordinate;
    }

    public double getyCoordinate() {
        return yCoordinate;
    }

    public void setyCoordinate(double yCoordinate) {
        this.yCoordinate = yCoordinate;
    }

    public static void main(String[] args) {
        springExr point1 = new springExr(3.5, 1.5);
        springExr point2 = new springExr(6, 4);

        System.out.println("Distance of point1 from origin is "+point1.calculateDistance());
        System.out.println("Distance of point2 from origin is "+point2.calculateDistance());
        System.out.println("Distance of point1 from point2 is "+point1.calculateDistance(point2));

        //Create more objects for testing your code

    }
}
