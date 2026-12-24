package mypack;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class DBConnection
{
	static Connection con;
	public static Connection getCon() throws SQLException
	{
		try
		{
			String url,user,password;
			ResourceBundle rb=ResourceBundle.getBundle("mypack.db");
			url=rb.getString("url");
			user=rb.getString("user");
			password=rb.getString("password");
			Class.forName(rb.getString("driver"));
		 con=DriverManager.getConnection(url,user,password);
		}
		catch(Exception ee)
		{
			System.out.println(ee);
		}
		return con;
	}
}
	
