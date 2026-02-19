package progr;

public class reversewords {

	public static void main(String[] args) {
		String input = "I love java program";
		String[] words = input.split(" ");
		String result = "";
		
		for(String word : words) {
			String reverse = "";	
			
		
		
		for(int i = word.length()-1 ; i>=0 ; i--) {
			reverse = reverse + word.charAt(i);
}
     result = result + reverse + " ";
	}
System.out.print(result);
}
}
