package day14;

public class CustomException01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//password
		
		

		
		String password1 = null;
		String password2 = "abc";
		String password3 = "abc123";
		

		
		
	}

}

class PasswordTest{
	//비밀번호는 null 일 수 없음
	//비밀번호 길이는 5자 이상
	
	
	private String password;

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		//exception 조건 처리
		if(password == null) {
			throw new PasswordException("비밀번호는 null일 수 없습니다.");
		}
		if(password.length()<5) {
			throw new PasswordException("비밀번호의 길이가 5자 미만입니다.");
		}
			
		this.password = password;
	}

	
	
}