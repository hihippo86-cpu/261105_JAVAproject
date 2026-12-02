package day14;
import 	java.util.List;
import java.util.Map;
import 	java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import 	java.util.Set;

public class Collection01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//콜렉션 프레임워크 : 표준화된 방식의 자료 구조
		//List , Set, Map -인터페이스 반드시 구현 클래스로 객체를 생성
		/*배열처럼 데이터를 묶어서 관리할 때 사용
		 * -다형성을 이용한 객체지향적 설계를 통해 표준화된 방식으로 제공
		 * -이미 구현되어 있는 API를 사용하면 되기 때문에 익히고 설계하는 시간이 줄어든다.
		 * -재사용 촉진
		 * -컬렉션 프레임워크에서 저장할 수 있는 데잍커는 오로지 객체
		 * (기본 8개 자료형은 사용 불가)
		 * 즉,인트나 더블같은 자료형은 인티저,터블 같은 형태의 레퍼클래스로 BOXING 하여 사용
		 * 
		 * 
		 * LIST 배열과 동일
		 * -같은 타입의 값을 하나씩 저장
		 * -인덱스를 가진다(순서를 보장,중복허용)
		 * -배열대신에 가장 많이 사용하는 구조
		 * 
		 * SET
		 * -같은 타입의 값을 하나씩 저장
		 * -인덱스가 없음(순서를 보장 안함,중복안됨)
		 * -중복값이 들어오면 덮어쓰기 
		 * 
		 * 
		 * MAP
		 * -값을 두개씩 저장. (KEY : VALUE) 쌍으로 묶어서 저장
		 * -인덱스는 없지만 키가 인덱스 역할을 함.
		 * -키는 중복저장이 안됨. 하지만 밸류는 중복저장 가능함.
		 * -키는 중복되면 덮어씀.
		 * -물건:가격, 학생:성적, 아이디:비번 이런거에 사용함
		 * 
		 * Wrapper class
		 * -기본 타입에 대응되는 클래스 타입의 값을 래퍼 클래스.
		 * 기본타입        클래스타입
		 * int           Integer
		 * char          Character
		 * double        Double
		 * long          Long
		 * byte          Byte
		 * boolean       Boolean
		 * float         Float
		 * short         Short
		 * 
		 * 
		 * 기본타입에서 클래스 타입으로 바꾸는걸 박싱한다. Boxing
		 * 클래스 타입에서 기본타입으로 빠져나오는걸 언박싱 한다. unBoxing
		 * 
		 * 래퍼클래스는 산술연산을 위한게 아님.
		 * 연산을 위해서는 언박싱으로 기본자료형으로 풀어야 한다. 
		 * 객체는 값만 참조할 수가 없다.그 안에 저장된 값은 직접 변경 불가능
		 * 연산을 해야 할 경우 언박싱해서 기본타입으로 변경 후 연산 . 그 후에 다시 박싱.
		 * 
		 * 
		 * list<클래스타입> 객체명 = new 구현클래스명 <클래스타입>();
		 * List 자식 - ArrayList(조회,검색), LinkedList(추가,삭제)
		 
		 *Set - Hashset(일반적), treeset(정렬) 
		 *Map - Hashmap(일반적),treemap 
		 *
		 *
		 *
		 *
		 *
		 *
		 */
		//부모기준으로 생성
		List<Integer> list = new ArrayList<Integer>();
		
		//자식기준으로 생성
		ArrayList<Integer> list2 = new ArrayList<Integer>();
		
		//클래스명 생략가능 - 오브젝
		ArrayList list3 = new ArrayList<Integer>();
		
		//선언시 클래스 저장 - 뉴 객체 생성시 클래스타입은 생략가능 (많이 사용함)
		List<Integer> list4 = new ArrayList<>();
		
		//set
		Set<Integer> set = new HashSet <>();
		
		//map
		Map <String ,Integer> map = new HashMap<>(); 
		
		
	}

}
