package com.besant.author;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertAuthor {
	
		public static void main(String[] args) {
			String url="jdbc:mysql://localhost:3306/lib";
			String username ="root";
			String pass="root";
			String query="insert into author (aid,name,address) values (?,?,?)";
			
			
			try {
				Scanner sc = new Scanner(System.in);
				Class.forName("com.mysql.cj.jdbc.Driver");
				System.out.println("driver class loaded");
				
				Connection con = DriverManager.getConnection(url,username,pass);
				System.out.println("connection established");
				
				PreparedStatement pr = con.prepareStatement(query);
				
				System.out.println("enter author id");
				int aid =sc.nextInt();
				sc.nextLine();
				System.out.println("enter author name");
				String name = sc.nextLine();
				System.out.println("enter author address");
				String address =sc.nextLine();
				pr.setInt(1, aid);
				pr.setString(2, name);
				pr.setString(3, address);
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



