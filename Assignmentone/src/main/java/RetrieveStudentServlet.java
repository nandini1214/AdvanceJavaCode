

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
import java.sql.ResultSet;

/**
 * Servlet implementation class RetrieveStudentServlet
 */
@WebServlet("/RetrieveStudentServlet")
public class RetrieveStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private Connection con = null;
	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		try {
            con = DBConnection.getCon();
            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            throw new ServletException(
                "Database connection failed", e
            );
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

            String sql = "SELECT * FROM student";

            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            pw.println("<html><body>");
            pw.println("<h2>Student Records</h2>");

            pw.println("<table border='1' cellpadding='10'>");

            pw.println("<tr>");
            pw.println("<th>ID</th>");
            pw.println("<th>Name</th>");
            pw.println("<th>Age</th>");
            pw.println("</tr>");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                pw.println("<tr>");

                pw.println("<td>" + id + "</td>");
                pw.println("<td>" + name + "</td>");
                pw.println("<td>" + age + "</td>");

                pw.println("</tr>");
            }

            pw.println("</table>");
            pw.println("</body></html>");

            rs.close();
            pst.close();

        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<h2>Error: " + e.getMessage() + "</h2>");
        }

	}

}
