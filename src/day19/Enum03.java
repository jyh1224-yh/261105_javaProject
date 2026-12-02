package day19;

//enum : 문서 상태

enum DocumentStatus{
	DRAFT{

		@Override
		public String getMassage() {
			// 문서 초안 요청 상태
			return "문서가 초안 상태입니다.";
		}
		
	},
	IN_REVIEW {
		@Override
		public String getMassage() {
			// 문서 검토 상태
			return "문서가 검토 중, 수정이 불가능합니다.";
		}
	},
	APPRROVED {
		@Override
		public String getMassage() {
			// 승인 상태
			return "문서가 승인 되었습니다.";
		}
	},
	REJECTED {
		@Override
		public String getMassage() {
			// TODO Auto-generated method stub
			return "문서가 반려 되었습니다, 재설정 해주세요";
		}
	};
	
	
	//얘를 쓰는 이유는 각 상태마다 리턴할 메세지를 구현
	public abstract String getMassage(); //추상메서드 
	
	
//멤버변수가 있다면 생성자는 필수이다!!!!!!!!!!!!!
}

class Document{
	private String title;
	private DocumentStatus status;
	
	public Document(String title, DocumentStatus status) {
		this.title = title;
		this.status = status;
	}

	//출력 메서드
	public void print() {
		System.out.println("[" + title+ "] 상태 " + status);
		System.out.println("-> " + status.getMassage());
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
		
		Document d = new Document("기획안", DocumentStatus.DRAFT);
		d.print();
		
		d.setStatus(DocumentStatus.IN_REVIEW);
		d.print();
		d.setStatus(DocumentStatus.APPRROVED);
		d.print();
		d.setStatus(DocumentStatus.REJECTED);
		d.print();

	}

}
