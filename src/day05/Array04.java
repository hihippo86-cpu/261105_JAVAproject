package day05;

public class Array04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int arr[] = {10,20,30,40,50,60};
//		int sum=0;
//		int avg=0;
//		
//		for(int i=0; i< arr.length; i++) {
//			sum = sum + arr[i];
//			avg = sum / arr.length;
//		}
//		
//		System.out.println("합계는" + sum);
//		System.out.println("평균은" + (double)avg);
		
		
//		
//		int max = arr[0];
//		int min = arr[0];
//		
//		for (int i=0; i<arr.length; i++) {
//			if (max < arr[i]) {
//				max = arr[i];
//			}
//			if(min >arr[i]) {
//				min = arr[i];
//			}
//
//		}
//		System.out.println(max);
//		System.out.println(min);

		
		// max 랑 array i번지
		
		int arr[] = {10,20,30,40,50,60};
		int max = arr[0];
		int min = arr[0];
		
		for (int i=0; i<arr.length; i++) {
			max = Math.max(max, arr[i]);
			min = Math.min(min, arr[i]);
		}
		System.out.println(max);
		System.out.println(min);
		
		
		
	}

}