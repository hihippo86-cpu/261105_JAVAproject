package word;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WordController {

	// 매서드로 분리해서 1. 단어를 등록하는 매서드
	// 2.단어 검색 하는 매서드
	// 3.단어 수정 하는 매서드
	// 4.전체 단어 출력 매서드
	// 5.단어 삭제 매서드
	// 6.워드파일로 내보내기
	// 7.종료

	List<Word> list = new ArrayList<>();

	// 단어등록 매서드
	public void insertWord(Scanner scan) {

		System.out.println("등록할 단어를 입력하세요.");
		String word = scan.next();
		List<String> meanList = new ArrayList<>();

		while (true) {
			System.out.println("뜻을 입력하세요. (종료 : 0 )");
			String mean = scan.next();

			if (mean.equals("0")) {
				break;
			}
			meanList.add(mean);
		}
		list.add(new Word(word, meanList));
	}

	public void searchWord(Scanner scan) {

		System.out.println("검색할 단어를 입력하세요.");
		String word = scan.next();

		int index = list.indexOf(new Word(word));

		if (index == -1) {
			System.out.println("해당 단어가 없습니다.");
			return;
		}

		System.out.println(list.get(index).getMean());
	}

	// 단어수정 매서드 -먼저 수정할 단어 입력, 해당 워드를 워드북에서 검색, 겟인덱스로 해당 단어 가져오기. 뜻 리스트 보여주기 , 몇번 뜻을
	// 수정할 지 숫자로 받기. no-1
	// 변경할 뜻 입력 받기.
	// 그 번지를 셋 민으로 가져와서 수정,
	public void modifyWord(Scanner scan) {

	    System.out.println("수정할 단어를 입력하세요.");
	    String word = scan.next();

	    int index = list.indexOf(new Word(word));

	    if (index == -1) {
	        System.out.println("없는 단어입니다.");
	        return;
	    }


	    list.get(index).printMean();

	    System.out.println("변경할 의미의 번호를 입력하세요.");
	    int no = scan.nextInt();

	
	    if (no < 1 || no > list.get(index).getMean().size()) {
	        System.out.println("없는 번호입니다. 다시 시도하세요.");
	        return;
	    }

	    scan.nextLine();

	    System.out.println("변경할 뜻을 입력하세요.");
	    String changeMean = scan.nextLine();


	    list.get(index).getMean().set(no - 1, changeMean);

	    System.out.println("수정 완료!");
	}

	// 전체단어 출력 매서드
	public void printhWord(Scanner scan) {
		for (Word w : list) {
			System.out.println(w.getWord() + " : " + w.getMean());
		}

	}

	// 단어삭제 매서드
	public void deleteWord(Scanner scan) {

		System.out.println("삭제할 단어를 입력하세요.");
		String word = scan.next();

		int index = list.indexOf(new Word(word));

		if (index == -1) {
			System.out.println("검색한 단어가 없습니다.");
			return;

		}
		System.out.println(list.get(index).getMean());
		list.remove(index);
		System.out.println("삭제 완료");
	}
	
	public void exportWord() throws IOException {
		BufferedWriter bw = new BufferedWriter(new FileWriter("word.txt"));
		
		StringBuffer sb = new StringBuffer();
		sb.append("----단어장----\n");
		
		for(Word w : list ) {
			sb.append(w);
			sb.append("\n");
			
		}
		bw.write(sb.toString());
		System.out.println("파일 입력 완료");
		bw.close();

	
	}
	

	// 종료 매서드

}
