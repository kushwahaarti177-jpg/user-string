
import java.util.Arrays;

public class Permutation {4
public static void main(String[] args) {
	String str ="abcd";
	char[] arr = str.toCharArray();
	System.out.println(Arrays.toString(arr));
	for(int i =0;i<arr.length;i++) {
		for(int j=1;j<arr.length;j++) {
			char temp =arr[1];
			arr[1]=arr[arr.length-1];
			arr[arr.length-1]= temp;
		}
		System.out.println("Adding log : "+Arrays.toString(arr));
	}
}
}
