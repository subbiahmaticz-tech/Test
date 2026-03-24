package progr;

public class arrayoccurrence {

	public static void main(String[] args) {
		
		int[] arr = {10,30,20,40,60,30,20,40};
		
		for(int i = 0; i<arr.length; i++) {
			int count =1;
			
			for(int j=i+1; j<arr.length;j++) {
				if(arr[i] == arr[j]) {
					count ++;
					
					arr[j] = -1;
				}
			}
			if(arr[i] != -1) {
				System.out.println(arr[i] + " : " + count);
			}
			
		}
	}
}
