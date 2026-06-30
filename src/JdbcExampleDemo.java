import java.sql.*;

public class JdbcExampleDemo {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String username="root";
            String password="Password";
            String url="jdbc:mysql://localhost:3306/Javademo";

            Connection c=DriverManager.getConnection(url,username,password);
            Statement s=c.createStatement();

            if(c != null){
                System.out.println("Connected Successfully to Javademo");
            }
            ResultSet r=s.executeQuery("SELECT * FROM student");
            while(r.next()) {
            	System.out.println(r.getInt("id")+""+r.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}