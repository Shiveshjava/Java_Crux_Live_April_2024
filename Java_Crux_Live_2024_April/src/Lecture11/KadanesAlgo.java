package Lecture11;

public class KadanesAlgo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {5,4,-1,7,8};
		int sum = 0;
		int ans = Integer.MIN_VALUE;
		
		for (int i = 0; i < arr.length; i++) {
			if(sum<0) {
				sum =0;
			}
			sum+= arr[i];
			ans = Math.max(ans, sum);
		}
		System.out.println(ans);
	}

}
