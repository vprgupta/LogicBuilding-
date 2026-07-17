
import java.util.*;
public class EvenOdd {
    int x;
    EvenOdd(int x){
        this.x =x;

    }
    static void Evenodd(int x){
        if(x%2==0)
        
            System.out.println("Even");
            else
                System.out.println("odd");
        
    }
    
}
class Test{
    public static void main(String args []){
        Scanner st=new Scanner(System.in);
        int number;
        System.out.println("enter the number:");
        number=st.nextInt();
        EvenOdd NumberCheck=new EvenOdd(number);
        EvenOdd.Evenodd(number);

    }
}
