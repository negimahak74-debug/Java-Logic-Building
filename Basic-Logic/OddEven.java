import java.util.Scanner;
public class OddEven {
    static boolean isEven(int n){
        boolean isEven=true;
        if(n<0){
            isEven=false;
        }
        if(n%2!=0){
            isEven=false;
        }
        else{
            isEven=true;
        }
         return isEven;
    }
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    boolean result=isEven(n);
    System.out.println(result);
    sc.close();
   }
    
}
