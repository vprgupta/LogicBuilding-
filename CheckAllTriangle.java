import java.util.*;

public class CheckAllTriangle {
    int a,b,c;
    CheckAllTriangle(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;

    }
    static void checkalltriangle(int a,int b,int c){
        if(a+b>c || b+c>a ||c+a>b)
            System.out.println("triangle:");
        {if(a==b && b==c )
            System.out.println("Equilateral");
        else if(a==b || b==c || c==a)
            System.out.println("isosceles");
        else
            System.out.println("Scalene");
    }
    }
    
}
class Test{
    public static void main(String args[]){
        Scanner st=new Scanner(System.in);
        System.out.println("enter the side of triangle:");
        int side1=st.nextInt();
        int side2=st.nextInt();
        int side3=st.nextInt();
        CheckAllTriangle checkTriangle=new CheckAllTriangle(side1,side2,side3);
              checkTriangle.checkalltriangle(side1,side2,side3);


    }
}
