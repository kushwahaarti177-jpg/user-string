package stringPrcatice;

import java.util.Arrays;





public class EncodingAndDecoding {
	public static void main(String[] args) {
		String str = "111001001011101101110011";
	    
	    StringBuilder  encode=str.startsWith("000")?  dna(str): rna(str);
	    System.out.println(encode);
	     }
		
		public static StringBuilder dna(String str) {
	    String[] splitBinaries = str.split("(?<=\\G...)");
	    System.out.println(Arrays.toString(splitBinaries));
	    StringBuilder sb = new StringBuilder();
	    for(String bnry:splitBinaries) {
	    switch(bnry) {
	    case "001"-> sb.append('C');
	    case "010" -> sb.append('G');
	    case "011" -> sb.append('A');
	    case  "101","110" -> sb.append('T');	    
	    }
	    
	    }
      return sb;
	}
		public static StringBuilder rna(String str) {
		    String[] splitBinaries = str.split("(?<=\\G...)");
		    System.out.println(Arrays.toString(splitBinaries));
		    StringBuilder sb = new StringBuilder();
		    for(String bnry:splitBinaries) {
		    switch(bnry) {
		    case "001"-> sb.append('C');
		    case "010" -> sb.append('G');
		    case "011" -> sb.append('A');
		    case  "101","110" -> sb.append('U');	    
		    }
		    
		    }
	      return sb;
		}	
}
