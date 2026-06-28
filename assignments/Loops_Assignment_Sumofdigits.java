package assignments;

public class Loops_Assignment_Sumofdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//****** Sum of digits of the number ******///
				int num = 4567;
				int sum = 0;
				
				for(int i=num;i>0;i/=10) {
					int remainder = i%10;
					sum += remainder;
				}
				System.out.println("The Sum of digits = " + sum);
			}


	}