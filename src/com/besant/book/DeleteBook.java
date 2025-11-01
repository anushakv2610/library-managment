package com.besant.book;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteBook {
	
		public static void main(String[] args) {
			String url="jdbc:mysql://localhost:3306/lib";
			String username ="root";
			String pass="root";
			
			String query="delete from book where bid=?";
			
			
			try {
				Scanner sc = new Scanner(System.in);
				Class.forName("com.mysql.cj.jdbc.Driver");
				System.out.println("driver class loaded");
				
				Connection con = DriverManager.getConnection(url,username,pass);
				System.out.println("connection established");
				
				PreparedStatement pr = con.prepareStatement(query);
				System.out.println("enter book id for delete");
				int bid=sc.nextInt();
				pr.setInt(1, bid);
				
				int res= pr.executeUpdate();
				
				if(res>0) {
					System.out.println("inserted suceesfully");
				}
				else {
					System.out.println("something went wrong");
				}
			}catch (ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}

	}






