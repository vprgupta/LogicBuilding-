import java.util.*;

public class GradeCheck {
    int grade;
    GradeCheck(int grade){
        this.grade=grade;

    }
    static void gradecheck(int grade){
        if(grade>=90)
            System.out.println("O");
        else if(grade>=80 && grade<90)
            System.out.println("E");
        else if(grade>=70 && grade<80)
            System.out.println("A");
        else if(grade>=60 && grade <70)
            System.out.println("B");
        else if(grade>=50 && grade<60)
            System.out.println("C");
        else if(grade>=40 && grade<50)
            System.out.println("D");
        else 
            System.out.println("fail");
    }
    
}
class Test{
    public static void main(String args[]){
        Scanner st=new Scanner (System.in);
        System.out.println("Enter the marks :");
        int grade=st.nextInt();
        GradeCheck checkgrade=new GradeCheck(grade);
        checkgrade.gradecheck(grade);



    }
}
