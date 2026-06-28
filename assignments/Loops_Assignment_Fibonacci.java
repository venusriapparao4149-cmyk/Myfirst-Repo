package assignments;

public class Loops_Assignment_Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count = 10;
		int num1 = 0;
		int num2 = 1;
		for(int i =0;i<count;i++) {
			System.out.print(num1 + " " );
			int num3 = num1+num2;
			num1=num2;
			num2=num3;
			
			
		}
	
	}

}
