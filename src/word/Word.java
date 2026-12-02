package word;

import java.util.Objects;
import java.util.List;

public class Word {
	private String word;
	private List<String> mean;
	
    public Word(String word, List<String> mean) {
        this.word = word;
        this.mean = mean;
    }
    
    public Word(String word) {
        this.word = word;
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
	
	//mean 출력 메서드
	public void printMean() {

	    int cnt = 0;

	    System.out.println("-----" + word + "------");

	    for (String m : mean) {
	        System.out.println("\t" + (cnt + 1) + ". " + m);
	        cnt++;
	    }

	    System.out.println("--------------------");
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

	@Override
	public String toString() {
		return "Word [word=" + word + ", mean=" + mean + "]";
	}
    

}
//단어 와 뜻 저장
//하나의 단어에 뜻이 여러개 저장 될 수 있도록하기
//뜻에 띄어쓰기 포함하기
//맵 대신 리스트로 만들기