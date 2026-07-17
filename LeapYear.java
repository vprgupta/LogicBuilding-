import java.util.*;

public class LeapYear {
    int year;
    LeapYear(int year){
       this. year=year;

    }
    static void leapyear(int year){
        if(year%400==0 || (year%4==0 && year%100 !=0))
        
            System.out.println("Leap Year");
            else
                System.out.println("Not a leap Year");

            
            
        }       
}
class Test{
    public static void main(String args[]){
        Scanner st=new Scanner (System.in);
        System.out.println("Enter the year:");
        int yr=st.nextInt();
        LeapYear YearCheck= new LeapYear(yr);
        LeapYear.leapyear(yr);
    }
}
