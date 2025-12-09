package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

		public static Connection getConnection() throws Exception {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/Empdb","root","Root123$");
		}
//		

//		public static Connection getConnection() {
//			// TODO Auto-generated method stub
//			return null;
//		}

//		public static Connection getConnection() {
//			// TODO Auto-generated method stub
//			return null;
//		}

//		public static Connection getConnection() {
//			// TODO Auto-generated method stub
//			return null;
//		}
//
//		public static Connection getConnection() {
//			// TODO Auto-generated method stub
//			return null;
//		}
	}