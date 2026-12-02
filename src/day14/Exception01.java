package day14;

public class Exception01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* Exception : 예외
		 * Error / Exception (Checked / Unchecked)
		 * Error -개발자가 복수할 수 없는 심각한 오류(코드에 문제가 아닌 외부 요인 원인)
		 * Exception -개발자의 코드에 의해 발생하는 경우(개발자가 코드를 수정할 수 있음)
		 * 
		 * Checked:컴파일 시점에서 일어나는 예외
		 * IOException /SQLException/FileNotFoundException...
		 * Unchecked :문법적인 오류는 없으나 (컴파일 시점에서는 문제가 되지 않음)
		 *   실행되는 시점에서 발생하는 예외
		 * 	 그외...
		 * 
		 * 실행시 (Unchecked) 발행할 수 있는 예외 들...
		 * -RumTimeException -문제가 발생될 때를 대비해서 미리 막을 수 있는 대응코드(예외처리)를 해줘야 함.
		 *  -예외처리를 통해 비정상 종료를 막을 수 있음.
		 *   -예외가 발생되면 발생 시점부터 코드는 중지 - 예외문구 출력(빨간글씨)
		 *   -예외처리 구문 이후는 정상 처리 됨.(정상 종료 가능)
		 *   
		 *   try~ catch 
		 *   try~ catch ~finally
		 *   
		 *   try구문 :예외가 발생할 가능성이 있는 구문을 작성
		 *   catch구문 : 트라이 구문에서 발생한 예외를 처리
		 *   finally구문 : 트라이 구문 이후에 반드시 실행되어야할 문구가 있다면 작성.(생략가능)
		 *   
		 * 
		 */
	}

}
