package progr;

public class countvowels {

	public static void main(String[] args) {
		String vow = "automation";
		int count = 0;
		
		for(int i = 0 ; i < vow.length() ; i++) {
			char ch = vow.charAt(i);
			
			if (ch == 'a' || ch == 'e' || ch == 'i' ||
	                ch == 'o' || ch == 'u') {
				count++;
			}
		}
		
		System.out.print(count);
	}

}
