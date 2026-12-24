package com.javastudent;
import java.sql.*;
/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	String ss="jdbc:mysql://localhost:3306/hiber";
		try(Connection con=DriverManager.getConnection(ss,"root","Nandini@4121"))
		{
System.out.println("Implementation class is\t"+con.getClass());
Statement st=con.createStatement();
ResultSet rs=st.executeQuery("select * from person");
while(rs.next())
{
	int no=rs.getInt(1);
	String name=rs.getString(2);
	int age=rs.getInt(3);
	System.out.println(no+"\t"+name+"\t"+ age);
}
}
catch(Exception ee)
{
	System.out.println(ee);
}

    }
}
