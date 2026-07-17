import java.util.*;
public class ValidTriangle {
    int a ,b,c ;
    ValidTriangle(int a, int b, int c)
    {
        this.a=a;
        this.b=b;
        this.c=c;
    }
    static void validtriangle(int a, int b,int c){
        if(a+b+c==180)
            System.out.println("Valid Triangle:");
        else
            System.out.println("Not a  valid Triangle:");
        
    }
    
}
class Test{
    public static void main(String args[]){
        Scanner st=new Scanner(System.in);
        System.out.println("Enter the degrees triangle:");
        int side1=st.nextInt();
        int side2=st.nextInt();
        int side3=st.nextInt();
        ValidTriangle  checkTriangle=new ValidTriangle(side1,side2,side3);
        checkTriangle.validtriangle(side1,side2,side3);

    }
}

