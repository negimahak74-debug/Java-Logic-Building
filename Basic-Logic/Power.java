import java.util.Scanner;
class Power{
public boolean isPower(int x,int y){
    if(x==1){
        return y==1;
    }
    if(y<0){
        return false;
    }
    while(y%x==0){
        y=y/x;
    }
        return y==1;
    }

public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int x=sc.nextInt();
    int y=sc.nextInt();
    Power obj=new Power();
    boolean result=obj.isPower(x,y);
    System.out.println(result);
    sc.close();
}
}