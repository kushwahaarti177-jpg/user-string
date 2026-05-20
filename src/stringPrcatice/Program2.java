package stringPrcatice;

import java.util.Arrays;
import java.util.Scanner;

public class Program2 {
	
	public static void main(String[] args) {
	  String str = "aabbbcdddde";
	   int k =0 ;
	  int cnt=1;
	   for(int i =0;;cnt=1) {
		   for(int j= i+1;j<str.length()-1;j++) {
		   if(str.charAt(i)==str.charAt(j)) cnt++;
		   else {
			   i +=cnt;
			   k = i;
		   }
		   }
		   System.out.print(str.charAt(k)+""+cnt);
	  }
	   
	   
	}
	}
	
	  
		    
		
	  

	


