import java.util.Scanner;

public class images {
    public void Square(String name){
        String hi = "Square";
        int j = 10;
        if (hi.equals(name)){
            for (int i = 0;i<j; i++){
                System.out.print("* ");
            }
            System.out.println();
            for (int l = 0; l<(j/2); l++){
                System.out.print("* ");
                for (int p = 0; p < j-2; p++) {
                    System.out.print("  ");
                }
                System.out.println("*");
            }
            for (int i = 0;i<j; i++){
                System.out.print("* ");
            }
        }else {
            System.out.println("this not correct name");
        }
    }

    public void Rectangale(String name){
        String hi= "Rectangle";
        int R = 10;
        if (hi.equals(name)){
            for (int i = 0; i<R ; i++){
                System.out.print("* ");
            }
            System.out.println();
            for (int j =0; j<R; j++ ){
                System.out.print("* ");
                for (int p =0; p<R-2; p++){
                    System.out.print("  ");
                }
                System.out.println("*");
            }
            for (int i = 0; i<R ; i++){
                System.out.print("* ");
            }
        }else {
            System.out.println("this not correct name");
        }
    }

    public void Circle(){
       int c = 10;
       for (int i = 0; i<c; i++){
           for (int j = 0; j ==2*i;j++){

           }
       }

        System.out.println("        *  *        ");
        System.out.println("     *        *     ");
        System.out.println("   *            *   ");
        System.out.println("   *            *   ");
        System.out.println("    *          *     ");
        System.out.println("        *  *        ");

    }
    public static void main(String[] args) {
        System.out.println("What do U want to Print like Circle,Rectangle,Square,Harts,Star,Pyramid and Triangle");
        images images = new images();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name : ");
       // String Name = sc.next();
        images.Circle();
    }
}
