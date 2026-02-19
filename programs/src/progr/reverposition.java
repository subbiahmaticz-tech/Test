package progr;

public class reverposition {

	public static void main(String[] args) {
		String input = "I love java";
		String[] words = input.split(" ");
		String result = "";
		
		for(int i = words.length-1; i>=0 ; i--) {
			result = result + words[i] + " ";
		}
		
		System.out.print(result);
	}

}
