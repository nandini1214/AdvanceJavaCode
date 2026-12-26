

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mypack.DBConnection;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Servlet implementation class StudentServ
 */
@WebServlet("/StudentServ")
public class StudentServ extends HttpServlet {
	private static final long serialVersionUID = 1L;
       private Connection con;
    
    public StudentServ() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		try {
			 con = DBConnection.getConnection();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");

        PrintWriter pw = response.getWriter();
        try {
        	int rollno = Integer.parseInt(
                    request.getParameter("rollno"));

            String name = request.getParameter("name");

            int age = Integer.parseInt(
                    request.getParameter("age"));

            String qualification =
                    request.getParameter("qualification");

            String sql = "INSERT INTO student "
                    + "(rollno, name, age, qualification) "
                    + "VALUES (?, ?, ?, ?)";
            try(PreparedStatement pst = con.prepareStatement(sql)){
            	pst.setInt(1, rollno);
                pst.setString(2, name);
                pst.setInt(3, age);
                pst.setString(4, qualification);
                int k = pst.executeUpdate();
                if (k > 0) {
                    pw.println("<h2>Student Registered Successfully</h2>");
                } else {
                    pw.println("<h2>Registration Failed</h2>");
                }
            }
        	
        }catch(SQLException e) {
        	e.printStackTrace();
            pw.println("Database operation failed");
        }catch(NumberFormatException e) {
        	pw.println("Invalid roll number or age");
        }
	}

}
