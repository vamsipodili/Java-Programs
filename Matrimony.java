import java.util.*;
class Matrimony{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        string s=sc.next();
        
        int a=sc.nextInt();
        if(s== Male){
            System.out.println("Gender is Male");
            System.out.println("Enter Age : ");
            if(a>=21){
                System.out.println("Eligible for Marriage");
            }
            else{
                System.out.println("Not Eligible");
            }
        }
        else{
            System.out.println("Gender is Female");
            System.out.println("Enter Age : ");
            if(a>=18){
                System.out.println("Eligible for Marriage");
            }
            else{
                System.out.println("Not Eligible");
            }
        }
    }
}