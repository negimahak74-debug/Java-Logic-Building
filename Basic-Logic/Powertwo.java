import java.util.Scanner;
public class Powertwo {
    public boolean isPowerofTwo(int n) {
        boolean isPowerofTwo=true;
        double x=Math.log(n)/Math.log(2);
        if(x==0){
            return n==1;
        }
        if(x!=(int)x){
           isPowerofTwo=false;
        }
        return isPowerofTwo;
}
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    Powertwo obj=new Powertwo();
    boolean result=obj.isPowerofTwo(n); 
    System.out.println(result);
    sc.close();
}
}
