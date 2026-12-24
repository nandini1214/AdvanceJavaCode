

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DBConnection;

/**
 * Servlet implementation class LoginServ
 */
@WebServlet("/LoginServ")
public class LoginServ extends HttpServlet {
	private static final long serialVersionUID = 1L;
    Connection con = null;
	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		try {
			con = DBConnection.getCon();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
        PrintWriter pw = response.getWriter();
        try {

            String sql = "SELECT * FROM register where login = ? and password = ?";
            String login = request.getParameter("login");
            String password = request.getParameter("password");
           
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, login);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();
            if(rs.next()) {
            	 int id = rs.getInt("id");
                 String name = rs.getString("name");
                 String address = rs.getString("address");
                 String email = rs.getString("email");
                 
                 
            	pw.println("Login Successfull");
            	pw.println("<h3>" + id + "</h3>");
                pw.println("<h3>" + name + "</h3>");
                pw.println("<h3>" + address + "</h3>");
                pw.println("<h3>" + email + "</h3>");
                
            }else {
            	pw.println("Invalid login info");
            }
            

//            while (rs.next()) {
//
//                int id = rs.getInt("id");
//                String name = rs.getString("name");
//                String address = rs.getString("address");
//
//                
//                pw.println("<h3>" + id + "</h3>");
//                pw.println("<h3>" + name + "</h3>");
//                pw.println("<h3>" + address + "</h3>");
//                pw.println("<h3>" + email + "</h3>");
//                pw.println("<h3>" + login + "</h3>");
//                pw.println("<h3>" + name + "</h3>");
//                pw.println("<h3>" + address + "</h3>");
//
//
//            }

//            pw.println("</table>");
//            pw.println("</body></html>");

            rs.close();
            pst.close();

        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<h2>Error: " + e.getMessage() + "</h2>");
        }
	}

}
