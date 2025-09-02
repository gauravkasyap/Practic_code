import java.util.Arrays;

public class TwoDArray {
    public int maximumWealth(int[][] accounts) {
        int o = 0;
        for (int i = 0; i < accounts.length;i++){
            int sum = 0;
            for (int j  = 0; j < accounts[i].length;j++){
                sum +=accounts[i][j];
            }
            if (sum>o){
                o = sum;
            }
        }
       return o;
    }
    public static void main(String[] args) {
        TwoDArray twoDArray = new TwoDArray();
        int [][] g = {{1,2,3,4,89},{5,6,7,8,78}};
        System.out.println(twoDArray.maximumWealth(g));

    }
}
