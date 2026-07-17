import java.util.*;

public class CaseCheck {
    char ch;
    CaseCheck(char c){
        ch=c;
    }
    static void casecheck(char c){
        if(c>='A' && c<='Z')
            System.out.println("UpperCase");
        else if( c>='a' &&c<='z')
            System.out.println("LowerCase");
        else if(c>='0' && c<='9')
            System.out.println("Digit");
        else
            System.out.println("Special character:");
    }
    
}
class Test{
    public static void main(String args[]){
        Scanner st=new Scanner(System.in);
        System.out.println("enter the character:");
        char ct=st.next().charAt(0);
        CaseCheck obj1=new CaseCheck(ct);
        CaseCheck.casecheck(ct);

    }
}
