package progr;

public class charduplicate {

	public static void main(String[] args) {
	
		String name = "automation";
		
		char[] ch = name.toCharArray();
		
		for(int i = 0; i < ch.length; i++) {

            for(int j = i + 1; j < ch.length; j++) {

                if(ch[i] == ch[j]) {
                    System.out.println(ch[i]);
				}
			}
		}
		
		
}
}
