import java.util.Scanner;
public class Kthbit {
    static boolean checkKthBit(int n, int k){
         boolean checkKthBit=true;
         if(n==0){
            checkKthBit=false;
         }
    int bitMask=1<<k;
    int newNum=bitMask&n;
    if(newNum==0){
     checkKthBit=false;
    }
    return  checkKthBit;
}
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int k=sc.nextInt();
    boolean result=checkKthBit(n, k);
    System.out.println(result);
    sc.close();
}
}
