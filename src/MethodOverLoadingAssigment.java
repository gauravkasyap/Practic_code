import java.awt.*;
import java.util.Objects;

public class MethodOverLoadingAssigment {
    public static void main(String[] args) {
        MethodOverLoadingAssigment bill = new MethodOverLoadingAssigment();
//************************Assignment1******************
//        double price = bill.findPrice(1001);
//        if(price>0)
//            System.out.println("Price of the selected item is $"+price);
//        else
//            System.out.println("The Item Id is invalid");
//
//        price = bill.findPrice("Puma","T-shirt",36);
//        if(price>0)
//            System.out.println("Price of the selected item is $"+price);
//        else
//            System.out.println("The values are not valid");

        //************************Assignment2******************
        MethodOverLoadingAssigment triangle1 = new MethodOverLoadingAssigment();
        MethodOverLoadingAssigment triangle2 = new MethodOverLoadingAssigment(1, 2, 6, 5, 5, 1);

        Point point1 = new Point(2, 1);
        Point point2 = new Point(4, 4);
        Point point3 = new Point(9, 1);
        MethodOverLoadingAssigment triangle3 = new MethodOverLoadingAssigment(point1, point2, point3);

        System.out.println("Perimeter of triangle1 is "+triangle1.calculatePerimeter());
        System.out.println("Area of triangle1 is "+triangle1.calculateArea());

        System.out.println("Perimeter of triangle2 is "+triangle2.calculatePerimeter());
        System.out.println("Area of triangle2 is "+triangle2.calculateArea());

        System.out.println("Perimeter of triangle3 is "+triangle3.calculatePerimeter());
        System.out.println("Area of triangle3 is "+triangle3.calculateArea());
    }
    //************************Assignment1******************
    public double findPrice(int itemId) {
        int price ;
        if (itemId==1001)
            price = 25;
        else if (itemId==1002)
            price = 20;
        else if (itemId==1003)
            price = 23;
        else if (itemId==1004)
            price = 18;
        else
            price = 0;

        return price;
    }
    public double findPrice(String Name,String itemType , int Size){
        int price ;
        if (Objects.equals(Name, "Reebok") && Objects.equals(itemType, "T-shirt") && (Size == 34 || Size == 36))
            price = 23;
        else if (Objects.equals(Name, "Reebok") && Objects.equals(itemType, "Skirt") && (Size == 38 || Size == 40))
            price = 18;
        else if (Objects.equals(Name, "Puma") && Objects.equals(itemType, "T-shirt") && (Size == 34 || Size == 36))
            price = 25;
        else if (Objects.equals(Name, "Puma") && Objects.equals(itemType, "Skirt") && (Size == 38 || Size == 40))
            price = 20;
        else
            price=0;
            return price;
    }
    //************************Assignment2******************
   private Point point1;
    private Point point2;
    private Point point3;

    public MethodOverLoadingAssigment(){
     this.point1 = new Point(0,0);
     this.point2 =new Point(1,1);
     this.point3 =new Point(2,5);
    }
    public MethodOverLoadingAssigment(double pointer1XCoordinate,double pointer1YCoordinate,double pointer2XCoordinate,double pointer2YCoordinate, double pointer3XCoordinate,double pointer3YCoordinate){
    this.point1 = new Point((int) pointer1XCoordinate,(int) pointer1YCoordinate);
    this.point2 = new Point((int) pointer2XCoordinate, (int) pointer2YCoordinate);
    this.point3 = new Point((int) pointer3XCoordinate, (int) pointer3YCoordinate);
    }
    public MethodOverLoadingAssigment( Point point1, Point point2 , Point point3){
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
    }
    public double calculatePerimeter(){
        double sideA = point1.distance(point2);
        double sideB = point2.distance(point3);
        double sideC = point3.distance(point1);
        double perimeter = sideA+sideB+sideC ;
    return Math.round(perimeter*100.0)/100.0;
    }
    public double calculateArea(){
        double a = point1.distance(point2);
        double b = point1.distance(point3);
        double c = point3.distance(point1);
        double s = (a+b+c)/2;
        double ar = Math.sqrt(s*(s-a)*(s-b)*(s-c));
        return Math.round(ar*100.0)/100.0;
    }

    public Point getPoint1() {
        return point1;
    }

    public void setPoint1(Point point1) {
        this.point1 = point1;
    }

    public Point getPoint2() {
        return point2;
    }

    public void setPoint2(Point point2) {
        this.point2 = point2;
    }

    public Point getPoint3() {
        return point3;
    }

    public void setPoint3(Point point3) {
        this.point3 = point3;
    }
}
