package dbconnector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class dbConnection {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		
		//mysql connector jar file
		//Need to Start Database Server in XAMPP Control Panel otherwise throws Communication Failure exception
		Class.forName("com.mysql.cj.jdbc.Driver"); //com.mysql.jdbc.Driver
		
		Connection connection= DriverManager.getConnection("jdbc:mysql://root@localhost/test");
		//"jdbc:mysql://localhost:3306/test","root","root" -> if connection contains Credentials
				
	    Statement statement=connection.createStatement();
				
		ResultSet result = statement.executeQuery("SELECT * FROM `student_details`");
		
		while(result.next())
		{
			System.out.println("ID:" +result.getInt(1));
			System.out.println("Name:" +result.getString(2));
		}
	}

}
