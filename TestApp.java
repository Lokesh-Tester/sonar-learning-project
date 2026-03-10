import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestApp {

    public static void main(String[] args) {

        String username = "admin";
        String password = "123456";   // Hardcoded password

        boolean flag = true;

        if(flag == true){   // Code smell
            System.out.println("Flag is true");
        }

        try {
            String userInput = "1 OR 1=1";

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb","root","root");

            Statement stmt = con.createStatement();

            String query = "SELECT * FROM users WHERE id=" + userInput; // SQL Injection risk

            stmt.executeQuery(query);

        } catch(Exception e){
            e.printStackTrace(); // Security issue
        }
    }
}
