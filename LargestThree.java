import java.util.*;

public class LargestThree {
    int a,b,c;
    LargestThree(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;

    }
    static void  largestthree(int a, int b, int c){
        if (a>b && a>c)
            System.out.println("A greater");
        else if(b>a && b>c)
            System.out.println("B is greater");
        else 
            System.out.println("C is greater");

    }

    
}
class Test {
    public static void main(String args[]){
        Scanner st= new Scanner (System.in);
        System.out.println("Enter the numbers a,b and c");
        int num1=st.nextInt();
        int num2=st.nextInt();
        int num3=st.nextInt();
        LargestThree NumberCheck=new LargestThree(num1,num2,num3);
        NumberCheck.largestthree(num1,num2,num3);
    }
}
