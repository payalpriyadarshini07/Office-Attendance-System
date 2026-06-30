package demo;

import java.sql.*;

public class ConnectionDummy {
	 static Connection c;
	 public static Connection getConntected() {
		 try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			c=DriverManager.getConnection("jdbc:mysql://localhost:3306/Javademo","root","Password");
			
		 } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }
		 return c;
	 }
}
