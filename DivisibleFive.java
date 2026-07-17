import java.util.*;

public class DivisibleFive {
    int x ;
    DivisibleFive(int x){
        this.x=x; 
    }
    static void divisiblebyfive(int x){
        if(x%5==0)
            System.out.println("Divisible by five");
        else
            System.out.println("not Divisible by five");
    }
    
}
class Test {
    public static void main(String args[]){
        Scanner st= new Scanner(System.in);
        System.out.println("Enter the Number:");
        int number=st.nextInt();
        DivisibleFive CheckNumber=new DivisibleFive(number);
        CheckNumber.divisiblebyfive(number);
    }
}
