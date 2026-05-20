package stringPrcatice;

import java.util.Arrays;

public class SamePositionReverse {
public static void main(String[] args) {
	String str ="alphxxdida";
	
	char[] arr= str.toCharArray();
	System.out.println(Arrays.toString(arr));
	System.out.println(reverse(arr));
	System.out.println(samePositionChar(str,reverse(arr)));
}
	public static String reverse(char[] arr ){
		String str2 = "";
		
	for(int i=arr.length-1;i>=0;i--) {
		str2 += arr[i]+"";
	}
	return(new String(str2));
		
	}
	public static int samePositionChar(String str,String str2) {
		int cnt =0;
		for(int i =0;i<str.length();i++) {
			if(str.charAt(i)==str2.charAt(i))
				cnt++;
		}
		if(cnt>0)
		return cnt;
		else
			return -1;
	
		
	}
}

