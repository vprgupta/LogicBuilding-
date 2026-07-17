import java.util.*;

public class DivisibleThreeFive {
    int number;
    DivisibleThreeFive(int x){
        x=number;
    }
    static void divisiblebyThreeFive(int x){
        if(x%3==0 && x%5==0)
            System.out.println("Divisible by Three and Five");
        else
            System.out.println("Not Divisible by Three and Five");
            
    }
    
}
class Test{
    public static void main(String args[]){
        Scanner st=new Scanner (System.in);
        System.out.println("enter the number:");
        int number=st.nextInt();
        DivisibleThreeFive NumberCheck=new DivisibleThreeFive(number);
        NumberCheck.divisiblebyThreeFive(number);



    }
}
