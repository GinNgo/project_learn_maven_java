package vn.iostar.configs;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
	private final String serverName = "LAPTOP-8RK08EOK";
	private final String dbName = "JAVAWEB;";
	private final String portNumber = "1435";
	private final String instance = "MSSQLSERVER2025";
	private final String password = "sa";
	private final String userID = "sa";
	
	public Connection getConnection() throws Exception {
		String url = "jdbc:sqlserver://" + serverName + "\\" + instance + ":" + portNumber  + ";encrypt=true;trustServerCertificate=true;databaseName=" + dbName;
		if (instance == null || instance.trim().isEmpty())
			url = "jdbc:sqlserver://" + serverName + ":" + portNumber + ";encrypt=true;trustServerCertificate=true;databaseName=" + dbName;
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		return DriverManager.getConnection(url, userID, password);
	}
	public static void main(String[] args) {
		try {
			System.out.println(new DBConnect().getConnection());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
