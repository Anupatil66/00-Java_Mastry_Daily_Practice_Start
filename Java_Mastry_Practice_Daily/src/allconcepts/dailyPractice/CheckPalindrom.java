package allconcepts.dailyPractice;

public class CheckPalindrom {

	public static void main(String[] args) {
		int num = 121;
		int original = num;
		int reverse = 0;

		// loop here
		while(num > 0) {
			int digit = num % 10 ;
			reverse = reverse * 10 + digit;
			num = num / 10;
		}
		System.out.println(reverse);
		// compare here
		if(original == reverse) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not palindrome");
		}
	}

}
