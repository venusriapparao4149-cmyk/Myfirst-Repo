package assignments;

public class Program3_Assignemnt3_ifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks = 68;
		if(marks>=90)
		{
			System.out.println("Student Grade is A");
			
		}
		else if(marks>=75)
		{
			System.out.println("Student Grade is B");
		}
		else if(marks>60)
		{
			System.out.println("Student Grade is C");
		}
		else if(marks>40)
		{
			System.out.println("Student Grade is D");
		}
		else if(marks>0)
		{
			System.out.println("Student Grade is Fail");
		}
		else {
			System.out.println("Invalid Input");
			
		}
		

	}

}
