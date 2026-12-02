package day19;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class File02 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		// fileWriter
		FileWriter fw = new FileWriter("test.txt");

		for (int i = 1; i <= 10; i++) {
			String data = i + ".test data!!\n"; // 쓸 데이터
			fw.write(data);
		}

		fw.close();

		FileWriter fw2 = new FileWriter("test.txt", true);
		// 추가모드 : 기존에 있던 파일에 ㅔ이터 추가하기
		for (int i = 1; i <= 10; i++) {
			String data = i + ".test data!!\n"; // 쓸 데이터
			fw2.write(data);
		}

		fw2.close();

		// printwriter
		PrintWriter pw = new PrintWriter("writer.txt");
		for (int i = 0; i <= 10; i++) {
			String data = i + ".test data!!\n";
			pw.write(data);
			
		}

		pw.close();
		
		
		//바이트 기반 스트림
		FileOutputStream output = new FileOutputStream("out.txt");
		for (int i = 0; i <= 10; i++) {
			String data = i + ".test 바이트 기반 스트림!!\n";
			output.write(data.getBytes());
	}
		output.close();
}
}