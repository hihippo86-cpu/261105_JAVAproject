package day09;

import java.util.Arrays;

public class Class05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TV t = new TV("삼성");
		System.out.println(t.toString());
		t.printInfo();
		t.power();
		t.power();
		t.chDown();
		t.volDown();
	}

}

class TV {
	// brand , power ,ch(20까지) ,vol, favor[]
	// 파워를 켜야 채널이나 볼륨을 조절할 수 있어
	// 채널이 20번 이상되면 1번으로 돌아감(순환구조)
	// 채널 다운도 1이하되면 20으로
	// 볼륨은 10까지
	// 볼륨 0이면 음소거
	// 선호채널 등록-5개까지만 등록 가능하도록 배열에 넣기
	// 선호채널 리스트 보기 

	private String brand;
	private boolean power;
	private int ch;
	private int vol;
	private int [] favor = new int[5]; //객체를 직접 여기서 생성
	private int i;

	public TV() {
	} // 기본 생성자

	public TV(String brand) {
		this.brand = brand;
		this.ch = 3;
		this.vol = 3;
	}
	

	public void printInfo() {
		System.out.println(brand+" "+ "현재 채널은 " + ch+ "," + " "+ "현재 볼륨은 "+vol+ " 입니다.");
	}

	// TV켜기 (끄기)
	public void power() {
		if (power == false) { // 비교일 땐 ==2개
			power = true; // 대입일 땐 =1개
			System.out.println("TV가 켜졌습니다.");
		} else {
			power = false;
			System.out.println("TV가 꺼졌습니다.");
		}

	}

	// 채널 업 (tv가 켜져있을 때만 가능)
	public void chUp() {
		if (power == false) {
			System.out.println("TV를 먼저 켜주세요.");
		} else {
			this.ch++;
			if(ch>20) {
				ch = 1;
			}
			System.out.println("현재 채널:" + ch);
		}
	}
	
	// 채널 다운 (tv가 켜져있을 때만 가능)
		public void chDown() {
			if (power == false) {
				System.out.println("TV를 먼저 켜주세요.");
			} else {
				this.ch--;
				if(ch<1) {
					ch = 20;
				}
				System.out.println("현재 채널:" + ch);
			}
		}
		
		//볼륨 up
		public void volUp() {
			if (power == false) {
				System.out.println("TV를 먼저 켜주세요.");
			} else {
				this.vol++;
				if(vol>10) {
					vol=10;
					System.out.println("최대볼륨 입니다.");
				}
				System.out.println("현재 볼륨:" + vol);
			}
		}
		
		//볼륨 down
				public void volDown() {
					if (power == false) {
						System.out.println("TV를 먼저 켜주세요.");
					} else {
						this.vol--;
						if(vol<=0) {
							vol=0;
							System.out.println("음소거 되었습니다.");
							return;
						}
						System.out.println("현재 볼륨:" + vol);
					}
				}
				
			@Override
				public String toString() {
					return "TV [brand=" + brand + ", power=" + power + ", ch=" + ch + ", vol=" + vol + ", favor="
							+ Arrays.toString(favor) + ", i=" + i + "]";
				}

				//favor 채널
				public void favor() {
					favor[i] = ch;
					i++;
				}
				
				public void favorList() {
					System.out.println(Arrays.toString(favor));
					
				}
				
				
				//toString : 멤버변수를 String 리턴

				public String getBrand() {
					return brand;
				}

				public void setBrand(String brand) {
					this.brand = brand;
				}

				public boolean isPower() {
					return power;
				}

				public void setPower(boolean power) {
					this.power = power;
				}

				public int getCh() {
					return ch;
				}

				public void setCh(int ch) {
					this.ch = ch;
				}

				public int getVol() {
					return vol;
				}

				public void setVol(int vol) {
					this.vol = vol;
				}
}
