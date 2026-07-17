import java.util.*;

public class PositiveNegative {
    int x;
    PositiveNegative(int x){
        this.x=x;
    }
    static void positiveNegative(int x){
    if(x>0)
        System.out.println("Positive");
        else if(x<0)
            System.out.println("Negative");
        else
            System.out.println("zero");
    }
    
}

class Test{
    public static void main(String args[])
    {  int number;
             Scanner st=new Scanner(System.in);
             System.out.println("Enter the Number:");
             number=st.nextInt();
             PositiveNegative NumberCheck=new PositiveNegative(number);
               NumberCheck.positiveNegative(number);    
            }
}
