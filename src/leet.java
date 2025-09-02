import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class leet {
// ***********************1480. Running Sum of 1D Array***************************
        public int[] runningSum(int[] nums) {
            int[] num = new int[nums.length];

            for (int i = 0; i < nums.length; i++) {
                int p = nums[i];
                for (int j = 0; j < i; j++) {
                    p +=  nums[j];
                }
                num[i] = p;
            }
            return num;
        }
//***************************1672. Richest Customer Wealth****************************
    public int maximumWealth(int[][] accounts) {
        int o = 0;
        for (int i = 0; i < accounts.length;i++){
            int k = 0;
            for (int j  = 0; j < accounts[i].length;j++){
                k +=accounts[i][j] ;
            }
            if(k>o){
                o=k;
            }
        }
        return o;
    }

//******************************412. Fizz Buzz**************************************
    public List<String> fizzBuzz(int n) {
            List<String> result = new ArrayList<>();

            for (int i = 1; i <= n; i++) {
                if (i % 15 == 0) {
                   result.add("FizzBuzz");
                } else if (i % 3 == 0) {
                   result.add("Fizz");
                } else if (i % 5 == 0) {
                   result.add("Buzz");
                } else {
                   result.add(Integer.toString(i));
                }
            }
            return result;
    }
    //************************1342. Number of Steps to Reduce a Number to Zero*********************
    public int numberOfSteps(int num) {
            int K=0;
            for (int i =0; num!=0 ;i++){
                if (num%2==0){
                    num = num/2;
                }else {
                    num =num-1;
                }
                K++;
            }
            return K;
    }
    //*****************************383. Ransom Note****************************************
    public boolean present(String ransom,String random){
        int p = 0;
        int k = 0;
        char[] randomChars = ransom.toCharArray();
        char[] perrfg = random.toCharArray();
        for(int i =0;i<random.length();i++){
            for (int j=0;j<ransom.length();j++){
                if (perrfg[i]==randomChars[j]){
                    randomChars[j] = '0';
                    perrfg[i]='1';
                    p++;
                }
            }
        }
        for (int i = 0; i<ransom.length();i++){
            k++;
        }
        if (p==k){
            return true;
        }else {
            return false;
        }
    }
    public static void main(String[] args) {
            leet Solution = new leet();
            // **************************1480. Running Sum of 1D Array*****************************
//            int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9};
//            int[] number = Solution.runningSum(nums);
//            for (int index = 0; index <= number.length - 1; index++ ) {
//                if (number[index] == 0) {
//                    break;
//                }
//                System.out.print(number[index]+" ");
//            }
// ***************************1672. Richest Customer Wealth******************************
//            int[][] account = {{1,2,3,4},{2,3,4,6}};
//            System.out.println(Solution.maximumWealth(account));

//******************************412. Fizz Buzz********************************
//            int num = 15;
//            List<String> num2 =  Solution.fizzBuzz(num);
//            for (int i = 0; i < num; i++) {
//                System.out.print(" " + num2.get(i) + " ");
//           }

//************************1342. Number of Steps to Reduce a Number to Zero*********************
//           int num = 14;
//           System.out.println(Solution.numberOfSteps(num));
        //*****************************383. Ransom Note****************************************
        String a ="aa";
        String b = "aba";
        System.out.println(Solution.present(a,b));
    }
}
