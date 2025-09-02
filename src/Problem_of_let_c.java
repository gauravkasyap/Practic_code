import java.util.Scanner;

public class Problem_of_let_c {
    public void Problem_Of_C_3_Q_a(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year : ");
        int year = sc.nextInt();
        float c1 = year/4f;
        float c2 = year/100f;
        float c3 = year/400f;
        if (c1%1==0 && c2%1==0 && c3%1==0){
               System.out.println("This is leap year");

        }else {
            System.out.println("This is ont leap year");
        }
    }

    public void Problem_Of_C_3_Q_b(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Character : ");
        char i =scanner.next().charAt(0);
        if (65<=i && i<= 90){
            System.out.println("A capital Latter");
        }else if (97<=i && i<=122){
            System.out.println("A small case integer");
        }else if (48<=i && i<=57) {
            System.out.println("A digit");
        } else if (0<=i || i<=47 || 57<=i || i<=64 || 91<=i || i<=96 || 123<=i || i<=127){
            System.out.println("special Symbol");
        }else {
            System.out.println("A digit or special symbol : "+i);
        }
    }

    public void Problem_of_C_3_Q_e(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day that late you summit : ");
        int fine = sc.nextInt();
        if(5>=fine){
            System.out.println("your fine 0.5₹");
        } else if( 6 <= fine && fine <= 10){
            System.out.println("your fine 5₹");
        }else if (10<fine && fine<=30){
            System.out.println("your fine 10₹");
        }else{
            System.out.println("Your membership is cancled");
        }

    }

   public void Problem_of_C_3_Q_f(){
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter First side: ");
       int FS = sc.nextInt();

       System.out.print("Enter Second side: ");
       int SS = sc.nextInt();

       System.out.print("Enter Third side: ");
       int TS = sc.nextInt();

       if (FS + SS > TS && FS + TS > SS && SS + TS > FS) {
           System.out.println("This is a triangle");
       } else {
           System.out.println("This is not a triangle");
       }

       sc.close();
   }

    public void Problem_of_C_3_Q_g(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First side: ");
        int FS = sc.nextInt();

        System.out.print("Enter Second side: ");
        int SS = sc.nextInt();

        System.out.print("Enter Third side: ");
        int TS = sc.nextInt();

        int f = (int) Math.pow ((int)Math.pow(FS,2)+(int)Math.pow(SS,2),0.5);
        int s =(int) Math.pow ((int)Math.pow(FS,2)+(int)Math.pow(TS,2),0.5);
        int l =  (int) Math.pow ((int)Math.pow(SS,2)+(int)Math.pow(TS,2),0.5);

        if(FS==SS || SS==TS || FS == TS ){
            System.out.println("Isosceles triangle");
        } else if (FS==SS && SS==TS && FS == TS) {
            System.out.println("equilateral triangle");
        } else if (FS!=SS && SS!=TS && FS!=TS) {
            System.out.println("scalene triangle");
        } else if (f==TS || s==SS || l == FS) {
            System.out.println("right angle triangle");
        }
    }

    public void problem_of_C_3_Q_last(){
    Scanner sc = new Scanner(System.in);
        System.out.print("Digits: ");
    int j = sc.nextInt();
        System.out.print("Digits: ");
    int f = sc.nextInt();
        System.out.print("Digits: ");
    int i = sc.nextInt();

    if (j>f && j>i){
        System.out.println("Gratter num: "+j);
    } else if (f>j && f>i) {
        System.out.println("Gratter num: "+f);
    }else {
        System.out.println("grater num: "+i);
    }
    }
    public static void main(String[] args) {
     Problem_of_let_c problem = new Problem_of_let_c();
     //problem.Problem_Of_C_3_Q_a();
     //problem.Problem_Of_C_3_Q_b();
        // problem.Problem_of_C_3_Q_e();
       // problem.Problem_of_C_3_Q_f();
       // problem.Problem_of_C_3_Q_g();
        problem.problem_of_C_3_Q_last();
    }
}
