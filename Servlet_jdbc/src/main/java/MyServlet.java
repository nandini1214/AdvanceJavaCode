

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Servlet implementation class MyServlet
 */
@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Connection con;
	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e1) {
			
			e1.printStackTrace();
		}
		String ss="jdbc:mysql://localhost:3306/hiber";
		try {
			con=DriverManager.getConnection(ss,"root","Nandini@4121");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}

	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter pw=response.getWriter();
		pw.println("hello world");
		pw.println("<br>");
		try
		{
		Statement st=con.createStatement();
		System.out.println("Implementation class of Statement is\t"+st.getClass().getName());
		ResultSet rs=st.executeQuery("select * from person");
		System.out.println("Implementation class of ResultSet is\t"+rs.getClass().getName());
		while(rs.next())
		{
			int no=rs.getInt(1);
			String name=rs.getString(2);
			int age=rs.getInt(3);
			pw.println(no+" "+name+" "+ age);
			pw.println("<br>");
		}
		}
		catch(Exception ee)
		{
			ee.printStackTrace();
		}

	}

}
