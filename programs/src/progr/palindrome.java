package progr;

public class palindrome {

	public static void main(String[] args) {
	
		String input = "malayalam";
		String pal = "";
		
		for(int i = input.length()-1; i>=0 ; i--) {
			pal = pal + input.charAt(i);
		}
		if(pal.equals(input)) {
		System.out.print(pal + " is a palindrome");
		}
		else {
			System.out.print(pal + " is not a palindrome");
		}
			
	}

}
