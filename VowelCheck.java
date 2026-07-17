import java.util.*;

public class VowelCheck {
    char ch;
    VowelCheck(char ch){
        this.ch=ch;
    }
    static void vowelcheck(char ch){
        if(ch=='a'||ch=='e'||ch=='o'||ch=='u'||ch=='i'||ch=='A'||ch=='E'||ch=='O'||ch=='U'||ch=='I'
        )
        System.out.println("vowel");
        else
            System.out.println("consonant");
    }

    }

    class Test{
        public static void main(String args[]){
            Scanner ch=new Scanner(System.in);
            System.out.println("Enter the Character:");
            char c=ch.next().charAt(0);
            VowelCheck check=new VowelCheck(c);
            check.vowelcheck(c);

            ch.close();





        }

    }
