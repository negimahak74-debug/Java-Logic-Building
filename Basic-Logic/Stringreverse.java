import java.util.Scanner;
public class Stringreverse {
    public static String reverseString(String s) {
     String rev="";
     for(int i=s.length()-1;i>=0;i--){
      rev+=s.charAt(i);
     }
     return rev;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        String result=reverseString(s);
        System.out.println(result);
        sc.close();
    }
}
