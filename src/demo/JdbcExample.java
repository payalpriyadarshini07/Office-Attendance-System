package demo;
import java.util.Scanner;

public class JdbcExample {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("Enter 1 to Insert student");
			System.out.println("Enter 2 to Show All student");
			System.out.println("Enter 3 to Delete student");
			System.out.println("Enter 4 to Update student");
			int input=sc.nextInt();
			
			
			if(input==1) {
				//Insert
				System.out.println("Enter student id:");
				int a=sc.nextInt();
				System.out.println("Enter student name: ");
				String b=sc.next();
				Student s=new Student();
				s.setId(a);
				s.setName(b);
				boolean x=StudentDao.insertStudent(s);
				if(!x) {
					System.out.println("Student not added");
				}
			}else if(input==2) {
				//Display
				StudentDao.displayStudent();
			}else if(input==3) {
				//delete
				System.out.println("Enter student id to delete:");
				int a=sc.nextInt();
				StudentDao.deleteStudent(a);
				
				
			
			}else if(input==4) {
			    // Update student
			    System.out.println("Enter student id:");
			    int id = sc.nextInt();

			    System.out.println("Enter new name:");
			    String name = sc.next();

			    Student s = new Student();
			    s.setId(id);
			    s.setName(name);

			    StudentDao.updateStudent(s);
			
			}else {
				//exit
				break;
			}
		}
	}
}
