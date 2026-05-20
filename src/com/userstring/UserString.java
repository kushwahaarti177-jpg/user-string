package com.userstring;

public final class UserString<userString> {
	private char [] arr;
	private int indx;
	public UserString() {                               // no argument contru
		arr= new char[0];
	}
	public UserString(StringBuilder sb ) {                //StringBuilder constructor
		this(sb.toString());
	}
	@Override
	public String toString() {                             //toString method
		if(arr.length==0)
		return "";
		String output = "";
		for(char ele : arr) {
			output += ele;
			
		}
		return output;
		
	}
	public int length() {
		return arr.length;                                         // length
	}
	
	
	public UserString(char[] arr) {                                  //char arry constructor
		this(arr,0,arr.length);
	}
	public UserString(char[] arr, int offset, int count) {           //char [], int ,int 
		if((offset+count)>arr.length) {
			throw new MyArrayIndexOutOfBoundException("index out of bound");
		}
		this.arr =new char[count];
		for (int i = offset,j=0; i < (offset+count); i++) {
			this.arr[j++]= arr[i];
			
		}
		
		
	}
	public UserString(String str) {                      //str contructor
		arr= new char[str.length()];
		for (int i = 0; i < arr.length; i++) {
			arr[indx++]= str.charAt(i);
			
		}
	}
	
	public UserString(byte [] arr) {                           //bye[] arr contructor
		this(arr,0,arr.length);
	}
	public UserString(byte[] arr, int offset, int count) {     //byte[],int,int
		if((offset+count)>arr.length) {
			throw new MyArrayIndexOutOfBoundException("index out of bound");
		}
		this.arr =new char  [count];
		for (int i = offset,j=0; i < (offset+count); i++) {
			this.arr[j++]= (char) arr[i];
			
			
		}
		
	}
	public UserString(StringBuffer sb) {                      //String Builder contructor
		this(sb.toString());
	}
	public char charAt(int index) {                //charAt method
		if(index<0 || index> arr.length-1) 
			throw new  MyArrayIndexOutOfBoundException("index out of bound exception");
		return this.arr[index];
			
	}
	public UserString toUpperCase() {
		UserString newstr = new UserString();
		char[] newArr = new char[this.arr.length];
		int inx =0;
		for(char ele: this.arr) newArr[indx] = ele;
		int indx1 =0;
		for(char ele: newArr) {
			if(ele>=97 && ele<=122) {
				newArr[indx++]= (char) (ele-32);
			}indx++;
		}
		return UserString(newArr)  ;
	}
	private UserString UserString(char[] newArr) {
		// TODO Auto-generated method stub
		return null;
	}
	public int indexOf(String s) {
		for(int i=0;i<=arr.length-s.length();i++) {
			int j;
			for(j=0;j<s.length();j++) {
				if(arr[i+j] != s.charAt(j)) break;
				
			}if(j==s.length()) return i;
		}
		return -1;
		
	}
	public int lastIndexOf(String s) {
		for(int i=arr.length-s.length();i>=0;i--) {
			int j;
			for(j=0;j<=s.length()-1;j++) {
				if(arr[i+j] != s.charAt(j)) break;
				
			}if(j==s.length()) return i;
		}
		return -1;
		
	}
	public UserString replace(char old,char newchar) {
		char [] temp = new char[arr.length];
		for(int i=0;i<this.length();i++) {
			temp[i]=(arr[i]==old)?newchar:arr[i];
			}
			return new UserString(temp);
		
		
	}

	public boolean contentEquals(StringBuilder str) {
		if(this.length()!= str.length()) return false;
	      for(int i =0;i<this.length();i++) {
	    	  if(arr[i]!=str.charAt(i)) 
	    		  return false;}
	    	   return true;
	     }
	public static UserString valueOf(int num) {
	
		return new UserString(String.valueOf(num));
	}

	}



