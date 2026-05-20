package tic.com;

import java.util.Arrays;
import java.util.Scanner;

public class TicToe {
	public static void main(String[] args) {
		startGame();
	}
	private static void startGame() {
		System.out.println("*****Game start****\n");
		int rows =3,column=rows;
		char[][] grid = createGrid(rows,column);
		for(char[] arr: grid) {
			Arrays.fill(arr, ' ');
			
		}
		boolean o = false;
		while(true) {
			if(!o) {
				boolean x = player(grid,'x');
				if(!x)
					continue;
			}
			checkWinner(grid);
			o = player(grid,'o');
			if(!o) {
				o=true;
				continue;
			}
			checkWinner(grid);
			o= false;
			
		}
		
	}
	private static void checkWinner(char[][]grid) {
		//horizontal
		int x =0,o=0;
		for(int i=0;i<=2;i++) {
			for(int j=0;j<=2;j++) {
				if(grid[i][j]=='x')
					x++;
				else if(grid[i][j]=='o')
					o++;
			}
			if(x==3) {
				displayGrid(grid);
				System.out.println("\n X is Winner \n");
				startGame();
			}else if(o==3) {
				displayGrid(grid);
				System.out.println("\n O is winner \n");
				startGame();
				
			}
			x=0;
			o=0;
		}
		//vertically
		x=o;
		o=0;
		for(int j=0;j<=2;j++) {
			for(int i =0;i<=2;i++) {
				if(grid[i][j]=='x')
					x++;
				else if(grid[i][j]=='o')
					o++;
				
			}
			if(x==3) {
				displayGrid(grid);
				System.out.println("\n X is winner \n");
				startGame();
				
			}else if (o==3) {
				displayGrid(grid);
				System.out.println("\n O is winner \n");
				startGame();
			}
			x=0;
			o=0;
		}
		if((grid[0][0]=='x'&&grid[1][1]=='x'&&grid[2][2]=='x')||(grid[0][2]=='x'&&grid[1][1]=='x'&&grid[2][2]=='x')){
			displayGrid(grid);
			System.out.println("\n X is winner \n");
			startGame();
		}else if ((grid[0][0]=='o'&&grid[1][1]=='o'&&grid[2][2]=='o')||(grid[0][2]=='o'&&grid[1][1]=='o'&&grid[2][2]=='o')){
			displayGrid(grid);
			System.out.println("\n o is Winner \n");
			startGame();
		}

		//Draw game
		for(int i =0;i<=2;i++) {
			for(int j= 0;j<=2;j++) {
				if(grid[i][j] == ' ')
					return;
			}
		}
		System.out.println("\n Draw \n");
		startGame();
		
	}

	private static boolean player(char[][] grid,char playerName) {
		displayGrid(grid);
		System.out.println("\n Enter your response "+playerName+" :");
		String response = new Scanner(System.in).next().toUpperCase();
		return checkRenponse(grid,playerName,response);
}
	private static boolean checkRenponse(char[][] grid,char playerName,String response) {
		int i = response.charAt(0)-65;
		int j= response.charAt(1)-49;
		if(i<0||i>2||j<0||j>2) {
			System.out.println("\n invalid response \n");
			return false;
		}
		if(grid[i][j] ==' ')
			grid[i][j] = playerName;
		else {
			System.out.println("\n response already submitted \n");
			return false;
		}
		return true ;
	}
	public static void displayGrid(char[][]grid) {
		System.out.println();
		for(int i =0;i<grid.length;i++) {
			for(int j =0;j<grid[i].length;j++) {
				System.out.printf("%2s",grid[i][j]);
				if(j<2)
					System.out.printf("%s","|");
				
			}
			if(i<2)
				System.out.printf("%n%5s%n"," ___________");
			
			
		}
		System.out.println();
	}
	private static char[][] createGrid(int rows,int column){
		char[] [] grid = new char[rows][column];
		return grid;
	}
}
