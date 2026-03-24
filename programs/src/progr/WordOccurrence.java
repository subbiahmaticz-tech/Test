package progr;

public class WordOccurrence {

	public static void main(String[] args) {
		String sen = "Autmation testing and Automation and power";
		
		String[] arr = sen.split(" ");
		
		for(int i = 0; i<arr.length; i++) {
			int count = 1;
			
			for(int j =i+1; j<arr.length; j++) {
				if(arr[i].equals(arr[j])) {
					count ++;
					
					arr[j] = "0";
				}
			}
			
			if(!arr[i].equals("0")) {
				System.out.println(arr[i] + " : " + count);
			}
		}

	}

}
