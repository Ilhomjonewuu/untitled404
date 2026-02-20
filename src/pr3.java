import java.util.Scanner;
public class pr3 {
    public static void main(String[] args){
        if(args.length==0){
            System.out.println("enter a string");

            return;


        }
        String str=args[0];
        int upper=0;
        int lower=0;
        for(int i=0; i<str.length(); i++){
            char ch=str.charAt(i);
            if(Character.isUpperCase(ch)){
                upper++;
            }else if(Character.isLowerCase(ch)){
                lower++;
            }
        }
        System.out.println("uppercase: "+upper);
        System.out.println("lowercase: "+lower);
    }
}
