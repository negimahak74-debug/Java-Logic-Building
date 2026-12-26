import java.util.Scanner;
public class Replace {
    public int convertFive(int n){
        if(n==0){
            return 5;
        }
        int num=0;
     while(n>0){
        int digit=n%10;
        if(digit==0){
         digit=5;
        }
        else{
            digit=digit;
        }
         num=num*10+digit;
        n=n/10;
     }
     int rev=0;
     while(num>0){
      int digit=num%10;
      rev=rev*10+digit;
      num=num/10;
     }
     return rev;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Replace obj=new Replace();
        int result=obj.convertFive(n);
        System.out.println(result);
        sc.close();
    }
}
