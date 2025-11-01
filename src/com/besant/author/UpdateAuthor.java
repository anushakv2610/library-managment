package com.besant.author;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateAuthor {
	
		public static void main(String[] args) {
			String url="jdbc:mysql://localhost:3306/lib";
			String username ="root";
			String pass="root";
			String query = "update author set name=? where aid=?";
			
			try {
				Scanner sc = new Scanner(System.in);
				Class.forName("com.mysql.cj.jdbc.Driver");
				System.out.println("driver class loaded");
				
				Connection con = DriverManager.getConnection(url,username,pass);
				System.out.println("connection established");
				
				PreparedStatement pr = con.prepareStatement(query);
				System.out.println("enter name ");
				String name=sc.nextLine();
				System.out.println("enter author id where to update");
				int aid =sc.nextInt();
				pr.setString(1, name);
				pr.setInt(2, aid);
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



