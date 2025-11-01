package com.besant.application;
import java.util.Scanner;

import com.besant.author.*;
import com.besant.book.*;

public class LibraryApplication {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("library mangment");
			System.out.println("1-insert author");
			System.out.println("2-delete author");
			System.out.println("3-update author");
			System.out.println("4-insert book");
			System.out.println("5-delete book");
			System.out.println("6-update book");
			System.out.println("0-exit");
			System.out.println("enter your choice");
			int choice =sc.nextInt();
			switch(choice) {
			case 1: com.besant.author.InsertAuthor.main(null); break;
			case 2: com.besant.author.DeleteAuthor.main(null); break;
			case 3: com.besant.author.UpdateAuthor.main(null); break;
			case 4: com.besant.book.InsertBook.main(null); break;
			case 5: com.besant.book.DeleteBook.main(null); break;
			case 6: com.besant.book.UpdateBook.main(null); break;
			case 0: System.out.println("exit");
			System.exit(0);
			default: System.out.println("invalid choice");






			}
			
		}
		
		
	}
	

}
