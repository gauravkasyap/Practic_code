import java.util.Scanner;

public class RandomProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the delete num:  ");
        int num = sc.nextInt();
        int[] arry = {1,2,3,2,5,4,2,8};

        for (int j = 0; j< arry.length; j++){
            if (arry[j] !=num) {
                System.out.print(arry[j] + " ");
            }
        }
    }
}
