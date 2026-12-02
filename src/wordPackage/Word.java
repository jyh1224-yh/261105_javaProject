package wordPackage;

import java.util.List;
import java.util.Objects;


public class Word {
	//단어와 뜻 두가지 저장
	//하나의 단어에 뜻이 여러개 저장될 수 있게
	//뜻에 띄어쓰기를 포함 // 단어만 맞으면 이미 등록된 단어, 중복은 안되게
	//컨트롤러 메인 따로, 메인에서 실행
	
	private String word;
	private List<String> mean;
	
	public Word() {
		
	}
	
	public Word(String word) {
		this.word = word;
	}
	public void print() {
		System.out.println(word);
		int cnt=0;
		for(String s : mean) {
			cnt++;
			System.out.println(cnt+". "+s);
		}
		System.out.println("=================");
	}
	
	
	
	
	public Word(String word, List<String>mean) {
		this.word = word;
		this.mean = mean;
	}

	public String getWord() {
		return word;
	}

	public void setWord(String word) {
		this.word = word;
	}

	public List<String> getMean() {
		return mean;
	}

	public void setMean(List<String> mean) {
		this.mean = mean;
	}

	@Override
	public String toString() {
		return word + mean ;
	}

	@Override
	public int hashCode() {
		return Objects.hash(word);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Word other = (Word) obj;
		return Objects.equals(word, other.word);
	}

	
	


}
