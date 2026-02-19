package progr;

public class arrlarnum {

	public static void main(String[] args) {
		int[] arr = {30,40,90,75,20};
		int max = Integer.MIN_VALUE;
		
		for(int i = 0; i < arr.length; i++) {
			max= Math.max(max,arr[i]);
		}
		
		int secmax = Integer.MIN_VALUE;
		
		for(int i =0; i < arr.length; i++) {
			if(max != arr[i]) {
				secmax = Math.max(secmax, arr[i]);
			}
		}
		System.out.print(secmax);
	}

}
