package day20;

public class Thread02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//runnable 구현방법
		System.out.println("main()>"+Thread.currentThread().getName());
		
		MyThread2 th = new MyThread2 ();
		//인터페이스로 구현한 스레드 객체는 스레드 실제 객체가 없어서 실행이 안됨.
		//스레드 객체를 만들어서 넣어줘야 함.
		
		Thread t = new Thread(th);
		t.start();
		
		Thread t2 = new Thread(new MyThread2 ()); 
		t2.start();
		
		//join() : 스레드가 실행을 마칠때까지 다른 스레드를 대기 상태로 만듬.
		//sleep(): 일정시간동안 스레드를 중지. (1초 = 1000)
		
		
		System.out.println("main end");
	}

}

class MyThread2 implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<=2000; i++) {
			System.out.println(i+".thread>"+Thread.currentThread().getName());
		}
	}
	
	
	
	
}