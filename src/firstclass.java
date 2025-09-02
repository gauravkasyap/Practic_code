import java.util.*;

public class firstclass {

    public String output(String s){
        StringBuilder str = new StringBuilder();
        String[] words = s.split(" ");
        for (int i = words.length-1; i>= 0; i--){
            str.append(words[i]);
            if (i != 0){
               str.append(" ");
            }
        }
        
        return str.toString();
    }


    public static void backprint(String s){
        Stack<String> stack=new Stack<>();
        StringBuilder sb=new StringBuilder();
        String[] sc=s.split(" ");
        for(int i=0; i<sc.length; i++ ){
            stack.push(sc[i]);
        }
        while(!stack.isEmpty()){
            sb.append( stack.pop() + " ");
        }
        System.out.println(sb.toString());
    }


    public static void main(String[] args){
        firstclass firstclass = new firstclass();
        String s="I LOVE MY INDIA";
        backprint(s);
        System.out.println(firstclass.output(s));
    }
}


