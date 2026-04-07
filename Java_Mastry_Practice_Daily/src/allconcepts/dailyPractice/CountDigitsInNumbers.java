package allconcepts.dailyPractice;

public class CountDigitsInNumbers {

	public static void main(String[] args) {
		// Count Digits in a Number
		
//		Input: 120345
//		Output: 5
//		need to count each digit 
		
		int input = 120345;
		int count = 0;
		
		while(input > 0) {
			int digit = input % 10;
			if(digit >= 0) {
				count++;
			}
			input = input / 10;
		}
		System.out.println(count);

	}

}
