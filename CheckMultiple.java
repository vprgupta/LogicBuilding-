import java.util.*;

public class CheckMultiple {
    int num1,num2;
    CheckMultiple(int num1,int num2){
        this.num1=num1;
        this.num2=num2;
}
static void multiplecheck(int num1,int num2){
    if(num1%num2==0)
        System.out.println("its"+num1 +"is multiple "+num2);
    else 
        System.out.println("Not multiple");
}
    
}
class Test{
    public static void main(String args[]){
        Scanner st=new Scanner(System.in);
        System.out.println("enter the numbers:");
        int num1=st.nextInt();
        int num2=st.nextInt();
        


    }
}
