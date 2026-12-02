package day20;

public class Thread03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1-50, 51-100  스레드, 합을 구하는 두개의 스레드 생성
		//스레드-0 1~50 출력 후 합계 -> 1초 대기
		//스레드-1 51~100 출력 후 합계 ->1초 대기
		//스레드-0 + 스레드-1 -> 메인 출력
		
		System.out.println("main () ->" + System.currentTimeMillis());
		
		JoinTest t = new JoinTest(1,50);
		JoinTest t2 = new JoinTest(51,100);
		
		t.start();


			try {
				t.join();
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		System.out.println("thread2 > total: " + t2.getTotal());
		
		System.out.println("last total>"+ (t.getTotal()+t2.getTotal()));
		
		System.out.println("main end() ->" + System.currentTimeMillis());
	}

}
class JoinTest extends Thread{
	
	
	private int start;
	private int end;
	private int total;
	
	public JoinTest(int start,int end) {
		this.start = start;
		this.end = end;	
	}
	
	
	public int getStart() {
		return start;
	}


	public void setStart(int start) {
		this.start = start;
	}


	public int getEnd() {
		return end;
	}


	public void setEnd(int end) {
		this.end = end;
	}


	public int getTotal() {
		return total;
	}


	public void setTotal(int total) {
		this.total = total;
	}


	@Override
	public String toString() {
		return "JoinTest [start=" + start + ", end=" + end + ", total=" + total + "]";
	}


	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=start; i<=end;i++) {
			System.out.println(i+"." + getName());
			total += i;
		}
	}
	
}