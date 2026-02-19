package progr;

public class numreverse {

	public static void main(String[] args) {
		int num = 123456789;
		int reverse = 0;
		
		while(num != 0) {
			int dig = num % 10;  //get the last digit
			reverse = reverse * 10 + dig;
			num = num / 10;   //remove the last digit
		}
		System.out.print(reverse);
	}

}

