package stringPrcatice;

public class LongPalindromeSubString {
	public static void main(String[] args) {
		String str = "ababaaaaba";
		int sub = countpalindromeSub(str);
		System.out.println(sub);
	}
	public static boolean isPalindrome(String str) {
		
		String rev ="";
		for(int i=0, j=str.length()-1;j>=0;i++ ,j--) {
			rev += str.charAt(j);//b
		
		}
		
		if(rev.equals(str)) {
			
			return true;
		}
		else return false;
	}
	public static int countpalindromeSub(String str) {
		int cnt=0;
		for(int i =0;i<str.length();i++) {
			for(int j =i+1;j<str.length();j++) { //1 2
				if(isPalindrome(str.substring(i,j+1)))
				cnt++;
			}		
		}
		return cnt;
	}

}
