package assignments;

public class Loops_Assignment_Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//***** Factorial of 6 *****///

		int num = 6;
		int factorial = 1;
		for(int i=1;i<=num;i++) {
			factorial = factorial * i;
			
		}
		System.out.println("Factorial of " + num + " is "  +  factorial);

	}

}
