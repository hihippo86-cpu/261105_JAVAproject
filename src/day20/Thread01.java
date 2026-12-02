package day20;

public class Thread01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//실제 작업을 수행하는 단위
		//프로그램이 실행히 되면 운영체제로 부터 메로리를 할당 받아 프로세스의 상태가 됨.
		//프로세스 안에 작은 작업단위를 쓰레드라고 함.
		//쓰레드는 실제 씨피유가 작업을 처리하는 단위
		//멀피쓰레드 :여러개의 쓰레드가 동시에 수행되는 프로그램을 의미함.
		//씨피유는 시간을 잘게 쪼개서 쓰레드를 번갈아 수행함.(시분할처리)
		//사용자 입장에거는 동시에 처리되는 듯한 효과를 가지게 함.
		//쓰레드는 각자 자신의 작업영역(수행공간) - 컨텍스트
		//공유된 자원 (자바에서는 - 스태틱) 이 있음.
		//여러 스레드가 그 공유된 자원을 서로 사용하려고 경쟁이 발생함.
		//그 경쟁구역을 임계영역 이라고 함.(크리티컬 섹션)
		//그 임계영역에서 공유자원에 대한 경쟁의 충돌 - 교착상태 라고 함. - 발생하지 않도록 잘 처리
		//동기화 (순차처리) 를 구현하여 충돌을 막을 수 있음
		//스레드의 상태변환
		//생성 (new) ->준비상태 (runnable) ->실행상태(running) -> 대기모드(waiting/blocking) -> 종료(terminated)
		// 쓰레드 구현방법 2가지.
		// 1. 쓰레드 클래스 상속하여 만들기
		// 2. runnable 인터페이스 구현하여 만들기
		//자바는 다중상속을 허용하지 않기 때문에 만약 클래스가 다른 클래스를 이미 상속중이라면, 인터페이스를 구현하여 사용
		
		System.out.println("main() >" + Thread.currentThread().getName());
		
		MyThread th = new MyThread();
		//스레스에서 런 실행할 때 스타트로 호출하기.
		th.start();		
		
		MyThread th2 = new MyThread();
		th2.start();
		System.out.println("main종료");
		
	}

}
class MyThread extends Thread{

	@Override
	public void run() {
		// 1-20000까지 반복 출력하는 구문 실행
		//getName() = 상속받은 스레스 이름
		for (int i =1; i<=20000; i++) {
			System.out.println(i+"thread>" + getName());
		}
		
	}
	//run() : 매서드 구현해서 사용하기.
	
	
}