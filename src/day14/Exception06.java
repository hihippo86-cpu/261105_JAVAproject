//package day14;
//
//import java.util.Random;
//import java.util.Scanner;
//
//public class Exception06 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		// 배열의 길이를 (size)입력받아 해당 길이의 배열을 생성
//		// 랜덤(0-100)으로 값을 채워 리턴하는 매서드.
//		// size 가 0이거나 작으면 예외 발생
//		// (math.random()*count ) +start
//		// count 가 0보다 작거나 같다면 예외발생
//		// size 가 0보다 작거나 같다며 예외발생
//		// 매개변수 - 사이즈,카운트,스타트
//
////		Scanner scan = new Scanner(System.in);
////		Random random = new Random();
////		
////	    System.out.println("배열의 크기를 입력하세요.");
////	    int size = scan.nextInt();
//	    
////	    try {
////	    }
////	    } catch (RuntimeException e) {
////	        System.out.println(e.getMessage());
////	    }
////	    
////
////	}
//
//	// 매개변수 - 사이즈,카운트,스타트
//	public static int [] arr (int size, int count, int start) {
//		if (size <= 0) {
//			throw new RuntimeException("배열의 크기가 0보다 커야 합니다.");
//
//		}
//
//		if (count <= 0) {
//			throw new RuntimeException("카운트가 0보다 커야 합니다.");
//		}
//	    int[] arr = new int[size];
//		for(int i=0; i<size; i++ ) {
//			arr[i] = (int)(Math.random()*count ) +start;
//		}
//				
//		return arr;
//	}
//
//}
