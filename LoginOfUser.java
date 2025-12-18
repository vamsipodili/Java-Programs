import java.util.*;
class Login{
    private String username;
    private String password;
    public void setUsername(String username){
        this.username=username;
    }
    public String getUsername(){
        return username;
    }
    public void setPassword(String password){
        if(password.length()>=8){
            this.password=password;
        }
        else{
            System.out.println("Password must be atleast 8 characters");
        }
    }
    public String getPassword(){
        return password;
    }
}
public class LoginOfUser{
    public static void main(String[]args){
        Login sc=new Login();
        sc.setUsername("Sai");
        sc.setPassword("password123");
        System.out.println(sc.getUsername());
        System.out.println(sc.getPassword());
    }
}