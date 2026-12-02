package day09;

public class Class04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car c = new Car("카니발",2025);
		c.printInfo();
		c.power();
		c.speedDown();

		

	}

}

class Car {
	// 기능 : 시동켜기 ,시동끄기 , 속도 up , 속도 down
	// power , speed(int)
	// name(string) , year (int or string)

	private String name;
	private int year;
	private boolean power;
	private int speed; // 4가지 멤버변수

	
	
	//생성자 - 멤버변수 아래
	//객체를 생성할 때 (new) 초기값을 지정해주는 역할
	//기본 생성자 : 컴파일러가 자동으로 제공 (컴파일시 생성자가 없으면..)
	// -object : null / 숫자 = 0 / boolean = false
	// -다른 생성자가 존재하면 자동으로 주지 않음
	// -기본생성자는 사용자가 직접 생성가능
	//생성자는 여러개 생성가능 (생성자 오버로딩)
	//생성자 오버로딩 조건 : 매개변수의 개수가 다르거나,타입이 달라야 함
	//생성자 이름은 클래스이름과 동일 
	
	//생성자는 리턴타입이 없는 매서드와 같은 구조
	// public 클래스명 (매개변수){
	// 멤버변수 값 설정;
	// } 

	//생성자 생성, 
	public Car() {} //기본 생성자
	
	//매개변수로 이름과 연식을 받아서 제공하기
	public Car(String name, int year) {
		this.name = name;
		this.year = year;
	}
	
	//출력메서드 
	
	public void printInfo() {
		System.out.println(name + "(년식: " +year+")");
	}
	
	
	// 시동켜기 (끄기)
	public void power() {
		if(speed ==0) {
			if (power == false) { //비교일 땐 ==2개
				power = true;     // 대입일 땐 =1개 
				System.out.println("시동이 켜졌습니다.");
			}else {
				power =false;
				System.out.println("시동이 꺼졌습니다.");
			}
			
		}else {
			System.out.println("속도를 먼저 줄여주세요.");
		}

	}

	// 스피드 업 (시동이 켜져있을 때만 사용) 
	public void speedUp() {
		if (power == false) {
			System.out.println("시동을 먼저 켜주세요.");
		}else {
			if(speed < 200) {
			this.speed += 30;
			System.out.println("현재 스피드:" + speed);
		}
		}
	}

	public void speedDown() {
		if (power == false) {
			System.out.println("시동을 먼저 켜주세요.");
		}else {
			if(speed != 0) {this.speed -= 30;
		System.out.println("현재 스피드:" + speed);
			}
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public boolean isPower() {
		return power;
	}

	public void setPower(boolean power) {
		this.power = power;
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}



}
