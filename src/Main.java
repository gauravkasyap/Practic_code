class Main {
    public static void main(String[] args) {
//        String s="*-/+-/p";
//        StringBuilder sb=new StringBuilder();
//        StringBuilder sbbb=new StringBuilder();
//        for(int i=0; i<s.length(); i++){
//            if(Character.isLetter(s.charAt(i))){
//                sb.append(s.charAt(i));
//            }
//            else{
//                sbbb.append(s.charAt(i));
//            }
//        }
//        if(sb.isEmpty()){
//            System.out.println();
//        }
//        else{
//            sb.append(sbbb);
//            System.out.println(sb);
//        }


            boolean ispalindrom=true;
            String s="Rapar";
            int i=0;
            int j=s.length()-1;
            while(i<=j){
                if(s.charAt(i)!=s.charAt(j)){
                    ispalindrom=false;
                }

                i++;
                j--;
            }
            if(ispalindrom==false){
                System.out.println(" not a palindrome");
            }
            else{
                System.out.println("it is  palindrome");
            }
        }

}