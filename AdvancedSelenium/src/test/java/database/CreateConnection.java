package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CreateConnection {

	public static void main(String[] args) throws Exception {
		
		String URL = "jdbc:mysql://localhost:3306/fireflink";
		String username = "root";
		String password = "admin";
		Connection con = DriverManager.getConnection(URL,username,password);
		System.out.println(con);
	}
}
