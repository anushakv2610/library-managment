package com.besant.book;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertBook {
	
		
			public static void main(String[] args) {
				String url="jdbc:mysql://localhost:3306/lib";
				String username ="root";
				String pass="root";
				String query="insert into book (bid,bname,price,aid) values (?,?,?,?)";
				
				
				try {
					Scanner sc = new Scanner(System.in);
					Class.forName("com.mysql.cj.jdbc.Driver");
					System.out.println("driver class loaded");
					
					Connection con = DriverManager.getConnection(url,username,pass);
					System.out.println("connection established");
					
					PreparedStatement pr = con.prepareStatement(query);
					
					System.out.println("enter book id");
					int bid =sc.nextInt();
					sc.nextLine();
					System.out.println("enter book name");
					String bname = sc.nextLine();
					System.out.println("enter price");
					int price =sc.nextInt();
					System.out.println("enter author of book with id");
					int aid =sc.nextInt();
					
					pr.setInt(1, bid);
					pr.setString(2, bname);
					pr.setInt(3, price);
					pr.setInt(4, aid);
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





