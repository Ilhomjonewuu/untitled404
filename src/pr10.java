import java.util.Scanner;
public class pr10 {
    public static void main(String[] args){
        char a='y';
        while(a=='y'){
            System.out.println("y or n");
            Scanner input=new Scanner(System.in);
            a=input.next().charAt(0);
        }
    }
}
