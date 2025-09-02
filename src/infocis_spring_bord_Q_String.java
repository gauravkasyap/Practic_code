import java.util.Scanner;
public class infocis_spring_bord_Q_String {

    //**********************Assignment_1**************

    public static String MoveSpacalCharactor(String Str){
        StringBuilder newt = new StringBuilder();
        StringBuilder kgh = new StringBuilder();
      for (int i = 0; i< Str.length(); i++) {
          char g = Str.charAt(i);
            if (Character.isLetter(g)){
                newt.append(g);
            }else {
                kgh.append(g);
            }
      }
      if (newt.isEmpty()){
          return null;
      } else {
          return newt.toString()+kgh.toString();
      }
    }

    //**************************Assignment_2*****************
    public static boolean checkPalindrome(String stri){
        StringBuilder words = new StringBuilder();
        for (int i = stri.length();i>0; i--){
            char j = stri.charAt((i-1));
            words.append(j);
        }
        if (words.toString().equals(stri)){
            return true;
        }else {
            return false;
        }
    }

    //**************************Assignment_3**********************
    public static String reverseEachWord(String str){
        StringBuilder reverse = new StringBuilder();
        String[] words = str.split(" ");
        for (String w : words){
                for (int i = w.length(); i>0; i--){
                    char j = w.charAt(i-1);
                    reverse.append(j);
                }
                reverse.append(" ");
        }
        return reverse.toString().trim();
    }


    public static void main(String[] args) {
        //***********************Assignment_1*****************

//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the later with special character(he will correct this) : ");
//        String str = sc.next();
//        System.out.println(MoveSpacalCharactor(str));

        //************************Assignment_2*****************

//        Scanner scc = new Scanner(System.in);
//        System.out.print("Enter Words : ");
//        String Str = scc.next();
//        if(checkPalindrome(Str)) {
//            System.out.println("The string is a palindrome!");
//        }
//        else{
         //   System.out.println("The string is not a palindrome!");
//        }

        //**************************Assignment_3**********************
        String Stin = "I am Gaurrav";
        System.out.println(reverseEachWord(Stin));
    }
}
