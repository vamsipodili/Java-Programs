import java.util.*;
class Matrimony{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        String F='Female';
        if(s.equals("F")){
            System.out.println("Gender is Female");
            System.out.println("Enter Age : ");
            if(a>=18){
                System.out.println("Eligible for Marriage");
            }
            else if(s.equals("M")){
                System.out.println("Eligible for Marriage");
            }
        }
        else{
                System.out.println("Not Eligible");
            }
    }
}
