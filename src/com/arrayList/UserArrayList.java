package com.arrayList;

import java.util.Iterator;

public class UserArrayList <E>  implements Cloneable{
	private final int initial_CAPACITY = 10;
	private E[] arr;
	private int indx;  //0 arr.length
	public UserArrayList() {                         //no argument contructor
		arr= (E[]) new Object[initial_CAPACITY];
		
	}
	 public UserArrayList(int initial_CAPACITY ) {
		 arr= (E[]) new Object[initial_CAPACITY];
		 
	 }
	 @Override
	 public String toString() {
		 if(indx==0) return "[]";
		 String op ="[";
		 for (int i = 0; i < indx-1; i++) {
			op  += arr[i]+",";
			
		}
		 op += arr[indx-1]+"]";
		 return op;
		 
	 }
	 
	 public boolean add(E ele) {
		 if(indx==arr.length) {
			 int newCap = newCapacity(arr.length);
			 E[] newArr = (E[]) new Object[newCap];
			 int i =0;
			  for(E ele1 : arr) {
				  newArr[i++] = ele1;
				  
			  }
			  arr = newArr;
		 }
		 arr[indx++] =ele;
		 return true;
	 }
	 private int newCapacity(int oldCapacity) {
		
		return (int) (oldCapacity*1.5);
	 }
	
	 public int size() {
		 return indx;
	 }
	 public boolean isEmpty() {
		 return indx ==0;
	 }
	 public E getFirst() {
		 if(size()==0) throw new UserNoSuchElementException();
		 return arr[0];
		 
	 }
   public E getLast() {
	   if(size()==0) throw new UserNoSuchElementException();
		 return arr[indx-1];
   }
   public int indexOf(Object obj) {
	   for(int i = 0; i<size()-1;i++) {
		   if(arr[i].equals((E)obj) return i;
	   }
	   return -1;
   }
   public int lastIndexOf(Object obj) {
	   for(int i =size()-1; i>=0;i--) {
		   if(arr[i].equals((E)obj) return i;
	   }
	   return -1;
   }
   public boolean containsOf(Object obj) {
	   return indexOf(obj)!= -1;
   }
   public E remove(int indx) {
	   if(indx<0||indx>=size()) throw new UserIndexOutOfBoundException("indx"+indx+"out of bound for length"+size());
	   E temp = arr[indx];
	   for(int i =indx+1;i<=size();i++) 
		   arr[i-1] = arr[i];
		   arr[size()-1] = null;
		   this.indx--;
		   return temp;
	   
   }
   public E removeLast() {
	   return remove(size()-1);
   }
   public E removeFirst() {
	   return remove(0);
   }
   public void add(int indx,E ele) {
	   if(indx<0||indx>=size()) 
		   throw new UserIndexOutOfBoundException("indx"+indx+"out of bound for length"+size());
       if(arr.length==size()) {
    	   E[] newArr = (E[]) new Object[newCapacity(arr.length)];
    	   int i =0;
    	   int ni = 0;
    	   while(i<indx) {
    		   newArr [ni++] =arr[i++];
    		   
    	   }
    	   newArr[ni++]=ele;
    	   while(i<size()) {
    		   newArr[ni++] =arr[i++];
    		   
    	   }
    	   this.indx++;
    	   arr = newArr;
    	   return;
       }
	   for(int i = size()-1;i>=indx;i--) {
		   arr[i+1]= arr[i];
	   }
	   arr[indx]= ele;
	   this.indx++;
   }
     public void addFirst(E ele) {
	   add(0,ele);
    }
      public void addLast(E ele) {
	   add(size()-1,ele);
   }
     public E set(int indx,E ele) {
    	 if(indx<0||indx>=size()) 
  		   throw new UserIndexOutOfBoundException("indx"+indx+"out of bound for length"+size());
    	 E temp = arr[indx];
    	 arr[indx]= ele;
    	 return temp;
    	 
     }
     public void trimToSize() {
    	 if(arr.length==size()) {
    		 return;
    	 }
    	 E[] newArr =(E[]) new Object[size()];
    	 for(int i =0;i<size();i++) {
    		 newArr[i] =this.arr[i];
    	 }
    	 arr= newArr;
     }
     public void ensureCapacity(int cap) {
    	 if(arr.length>=cap) return;
    	 E [] newArr = (E[]) new Object[cap];
    	 for(int i = 0;i<size();i++)
    		 newArr [i] = this.arr[i];
     }
     @Override
     public Object clone() throws CloneNotSupportedException {
    	 return super.clone();
    	 
     }
     public Object[] toArray() {
    	 Object [] newArr = new Object[size()];
    	 
     }
}
