import java.util.*;

public class Temperature {
    int temp;
    Temperature(int temp){
        this.temp=temp;
    }
    static void temperature(int temp)
    {
        if(temp <25)
            System.out.println("cold");
        else if(temp>20 && temp<50)
            System.out.println("Warm");
        else
            System.out.println("Hot");
    }
    
}
class Test{
    public static void main(String args[]){
        Scanner st=new Scanner (System.in);
        System.out.println("enter the temperature  :");
        int temp=st.nextInt();
        Temperature temp1=new Temperature(temp);
        temp1.temperature(temp);


    }
}
