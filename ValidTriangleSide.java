import java.util.*;

public class ValidTriangleSide {
    int a,b,c;
    ValidTriangleSide(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
    }
    static void validtriangleside(int a,int b,int c){
        if(a+b>c || b+c>a ||a+c>b)
            System.out.println("Valid Triangle");
        else
            System.out.println("Not a valid Triangle:");
    }
    
}

class Test{
    public static void main(String args[]){
           Scanner st=new Scanner(System.in);
           System.out.println("Enter the sides of the triangle:");
           int side1=st.nextInt();
           int side2=st.nextInt();
           int side3=st.nextInt();
           ValidTriangleSide checkTriangle=new ValidTriangleSide(side1,side2,side3);
           checkTriangle.validtriangleside(side1,side2,side3);


                
        }
}
