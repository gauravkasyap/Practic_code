import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCodeDayQ {
    public int findSpecialInteger(int[] arr) {
        int c = 0 ;
        int num  = 0;
        for (int i = 0; i<arr.length;i++){
            int p = 0;
             for (int g = i; g<arr.length;g++){
                 if (arr[i]==arr[g]){
                     p++;
                 }
                 if (p>c){
                     c = p;
                     num= arr[i];
                 }
             }
        }

        return num;
    }
    //******************************1007.Minimum number of rotations for equal Row***********************
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int[] top = new int[tops.length];
        int[] bottom = new int[bottoms.length];
        int tH = 0;
        int bH = 0;
        int c = 0 ;
        int p = 0;
        int tR = 0;
        int bR = 0;
        int rotation;
        for (int i = 0; i < tops.length; i++){ //NOPMD - suppressed AvoidArrayLoops - TODO explain reason for suppression
            int t = 0;
            int b = 0;
            top[i] = tops[i];
            bottom[i]= bottoms[i];
            for (int j = 0; j<tops.length; j++){
                //for top
                if (tops[i]==tops[j]){
                    t++;
                }
                if (t>c) {
                    c=t;
                    tH= tops[i];
                }
                //for bottom
                if (bottoms[i]==bottoms[j]){
                    b++;
                }
                if (b>p){
                    p=b;
                    bH = bottoms[i];
                }

            }
        }
        //fot tops rotation
        for (int i = 0 ; i< top.length;i++){ //NOPMD - suppressed AvoidArrayLoops - TODO explain reason for suppression
            if (tH==bottom[i] && bottom[i]!=top[i]){
                top[i] = bottom[i];
                tR++;
            }
        }
        int Tcount=0;
        for (int j : top) {
            if (j == tH) {
                Tcount++;
            }
        }
            if (Tcount==top.length){
                 rotation = tR;
            }else {
                for (int i = 0; i<bottoms.length;i++){ //NOPMD - suppressed AvoidArrayLoops - TODO explain reason for suppression
                    if (bH==tops[i] && bottoms[i]!=tops[i]){
                        bottoms[i] = tops[i];
                        bR++;
                    }
                }
                int bcount = 0;
                for (int i = 0; i< bottoms.length; i++){
                    if (bottoms[i]==bH){
                        bcount++;
                    }
                }
                if (bcount==bottoms.length){
                    rotation = bR;
                }else {
                    rotation =  -1;
                }
            }
        return rotation;
    }

    //***********************d-17,Sort colours**************************

    public void sortColors(int[] nums) {
      int[] colour = {0,1,2};
      int[] sortColour = new int[nums.length]  ;
      int index = 0;
      for (int i = 0; i<colour.length; i++){
          for (int j = 0; j<nums.length; j++){
              if (colour[i]==nums[j])
                  sortColour[index++] = nums[j];
          }
      }
      for (int i = 0; i<sortColour.length ; i++){
          System.out.print(sortColour[i]+" ");
      }
    }

    //*********************d-24, 2942. Find Words Containing Character***************
//  i am build the logic
//    public List<Integer> findWordsContaining(String[] words, char x) {
//        List<Integer> result = new ArrayList<>();
//        for (int i = 0; i< words.length; i++){
//                 String p = words[i];
//                for (int j = 0; j<p.length(); j++){
//                    if (p.charAt(j)==x){
//                        result.add(i);
//                        j =p.length()+1;
//                    }
//                }
//             }
//        return result ;
//    }

// This is build by chatgpt
public List<Integer> findWordsContaining(String[] words, char x) {
    List<Integer> result = new ArrayList<>();
    for (int i = 0; i < words.length; i++) {
        if (words[i].indexOf(x) != -1) {
            result.add(i);
        }
    }
    return result;
}

//************************D-19, 3024. Type of Triangle***********
public String triangleType(int[] nums) {
    if (nums[0] + nums[1] <= nums[2] || nums[0] + nums[2] <= nums[1] || nums[1] + nums[2] <= nums[0]) {
        return "none";
    }

    if (nums[0] == nums[1] && nums[1] == nums[2]) {
        return "equilateral";
    } else if (nums[0] == nums[1] || nums[1] == nums[2] || nums[0] == nums[2]) {
        return "isosceles";
    } else {
        return "scalene";
    }
}

//************************D-27, 2894. Division and no-division subtraction *********************
public int differenceOfSums(int n, int m) {
        int num1 =0,num2=0;
        for (int i = 0; i<n ; i++){
            if ((n-i)%m==0)
                num2 +=(n-i);
            if ((n-i)%m !=0)
                num1+=(n-i);
        }
return num1-num2;
}

    public static void main(String[] args) {
        LeetCodeDayQ leetCode = new LeetCodeDayQ();

//        int[]  arr = {1,2,2,2,6,6,6,6,6,7,10};
//        System.out.println(leetCode.findSpecialInteger(arr));
//        int[] tops = {3,5,1,2,3};
//        int[] bottoms = {3,6,3,3,4};
//        System.out.println(leetCode.minDominoRotations(tops,bottoms));

      //  int[] nums = {2, 0, 2, 1, 1, 0};
     //   leetCode.sortColors(nums);


//        String[] words = {"abc","bcd","aaaa","cbc"};
//        char x = 'z';
//        System.out.println(leetCode.findWordsContaining(words,x));

      //  int[] sides = {8,4,4};
        //System.out.println(leetCode.triangleType(sides));

        System.out.println(leetCode.differenceOfSums(5,1));
    }
}