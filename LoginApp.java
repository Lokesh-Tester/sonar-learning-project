import java.util.Scanner;

public class LoginApp {

    static String username = "admin";
    static String password = "admin123";   // Hardcoded password (SonarQube will flag)

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Login System");

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if(user.equals(username) && pass.equals(password)){
            System.out.println("Login Success");
        }else{
            System.out.println("Login Failed");
        }

        sc.close();
    }
}
