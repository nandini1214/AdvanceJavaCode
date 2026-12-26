

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FIrstServ
 */

public class FirstServ extends HttpServlet {
	private static final long serialVersionUID = 1L;

    

	
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		System.out.println("Inside init method");
	}
     
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();

        ServletConfig config = getServletConfig();

        String coder = config.getInitParameter("coder");

        ServletContext context = getServletContext();

        String group = context.getInitParameter("group");

        out.println("Servlet Parameter Demo");

        out.println("Coder : " + coder );

        out.println("Group : " + group );
	}

}
