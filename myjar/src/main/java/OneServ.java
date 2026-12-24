

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mypack.MyBean;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class OneServ
 */
@WebServlet("/OneServ")
public class OneServ extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public OneServ() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter pw=response.getWriter();
		pw.println("hello from maven servlet");
		MyBean mb=new MyBean(); 
		mb.setMessage("all the very best");
		pw.println("<br>  "+mb);

	}

}
