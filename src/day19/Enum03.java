package day19;

//enum 클래서 - 문서상태

enum DocumentStatus{
	DRAFT{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 초안 상태 입니다. 수정이 가능합니다.";
		}
		//메서드 넣기
	},
	IN_REVIEW{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 검토 중입니다. 수정이 불가능 합니다.";
		}
		
	},
	APPROVED{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 승인 되었습니다.";
		}
		
	}
	,
	REJECTED{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 반려 되었습니다. 다시 작성해주세요.";
		}
		
	};
	
	
	//각 상태마다 리턴할 메세지를 구현
	public abstract String getMessage(); //추상메서드
	
	//멤버변수가 있다면 생성자는 필수
	
}

class Document{
	private String title;
	private DocumentStatus status;
	
	public Document(String title,DocumentStatus status) {
		this.title = title;
		this.status = status;
	}
	
	//출력메서드
	public void print() {
		System.out.println("["+title+"]상태:"+status);
		System.out.println("->" + status.getMessage());
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public DocumentStatus getStatus() {
		return status;
	}

	public void setStatus(DocumentStatus status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Document [title=" + title + ", status=" + status + "]";
	}
}

public class Enum03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Document d = new Document("기획안",DocumentStatus.DRAFT);
		d.print();
		d.setStatus(DocumentStatus.IN_REVIEW);
		d.print();

	}

}
