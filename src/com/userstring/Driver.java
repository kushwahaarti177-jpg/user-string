package com.userstring;

import java.util.Arrays;

public class Driver {
	public static void main(String[] args) {
		char [] arr = {'a','b','c','d','k'};
		byte [] arr1 = {1,2,3,4,5};
		int num=100;
	  UserString  string = new UserString("hello");
		
//		StringBuffer sb   =   new StringBuffer("String Buffer");
	  StringBuilder sb1 =   new StringBuilder("hellooo");
//		UserString    str =   new  UserString("hello");
//	

		UserString str2 = new  UserString( arr,0,3);
//	    System.out.println(Arrays.toString(arr));
	     System.out.println(UserString.valueOf(num));
	    
		
		
		
	}

}
