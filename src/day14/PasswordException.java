package day14;

public class PasswordException extends IllegalArgumentException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L; //롱 형 자동
	
	/* 사용자 정의 exception 생성
	 * IllegalArgumentException : 매개변수를 잘못 사용되었을 때 발생하는 익셉션
	 * 사용자 지정 익셉션을 정의시 발생시키고자 하는 익셉션을 상속받아 사용
	 * */
	
	public PasswordException(String message) {
		super(message);
	}

}
