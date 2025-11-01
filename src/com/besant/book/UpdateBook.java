package com.besant.book;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateBook {

		
			public static void main(String[] args) {
				String url="jdbc:mysql://localhost:3306/lib";
				String username ="root";
				String pass="root";
				String query = "update book set bname=? where bid=?";
				
				try {
					Scanner sc = new Scanner(System.in);
					Class.forName("com.mysql.cj.jdbc.Driver");
					System.out.println("driver class loaded");
					
					Connection con = DriverManager.getConnection(url,username,pass);
					System.out.println("connection established");
					
					PreparedStatement pr = con.prepareStatement(query);
					System.out.println("enter book name ");
					String bname=sc.nextLine();
					System.out.println("enter book id where to update");
					int bid =sc.nextInt();
					pr.setString(1, bname);
					pr.setInt(2, bid);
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






