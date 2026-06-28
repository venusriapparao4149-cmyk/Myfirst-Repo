package assignments;

public class Loops_Assignment_numberofdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 987654;
		int digitcount = 0;
		for(int i=number; i>0; i/=10) {
			digitcount++;
		}
		System.out.println("Number of Digits = " + digitcount);
	}

}
