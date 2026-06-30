package demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentDao {
	public static void displayStudent() {
		try {

			Connection c=ConnectionDummy.getConntected();
			Statement st=c.createStatement();
			ResultSet result=st.executeQuery("SELECT * FROM student");
			while(result.next()) {
				System.out.println("ID :"+result.getInt("id"));
				System.out.println("NAME :"+result.getString("name"));
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	public static boolean insertStudent(Student s) {
		boolean res=false;
		try {

			Connection c=ConnectionDummy.getConntected();
			
			PreparedStatement ps=c.prepareStatement("INSERT INTO student (id,name) VALUES (?,?)");
			ps.setInt(1,s.getId());
			ps.setString(2, s.getName());
			ps.executeUpdate();
			res=true;
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		return res;
	}


	public static void deleteStudent(int id) {
		// TODO Auto-generated method stub
		try {

			Connection c=ConnectionDummy.getConntected();
			
			PreparedStatement ps=c.prepareStatement("DELETE FROM student WHERE id=?");
			ps.setInt(1, id);
			ps.executeUpdate();
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	
		
	}
	public static void updateStudent(Student s) {
	    try {
	        Connection c = ConnectionDummy.getConntected();

	        PreparedStatement ps = c.prepareStatement(
	        "UPDATE student SET name=? WHERE id=?");

	        ps.setString(1, s.getName());
	        ps.setInt(2, s.getId());

	        int rows = ps.executeUpdate();

	        if(rows > 0){
	            System.out.println("Student Updated Successfully");
	        } else {
	            System.out.println("Student Not Found");
	        }

	    } catch(Exception e) {
	        System.out.println(e.getMessage());
	    }
	}
}
