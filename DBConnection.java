import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static void main(String[] args) {

        try {
            String url = "jdbc:mysql://localhost:3306/student_db";
            String user = "root";
            String password = System.getenv("DB_PASSWORD");
            Connection con = DriverManager.getConnection(
                url, user, password
            );

            System.out.println("Database Connected Successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}