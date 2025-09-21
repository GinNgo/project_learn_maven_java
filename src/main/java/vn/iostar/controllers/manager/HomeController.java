package vn.iostar.controllers.manager;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/manager/home")
public class HomeController extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

//		String fullName = req.getParameter("name") + " " + req.getParameter("subName"); 
//		PrintWriter out = resp.getWriter();
//		resp.setContentType("text/html");
//		out.println("Hello "+ fullName);
//		out.close();
		RequestDispatcher rd = req.getRequestDispatcher("/views/manager/home.jsp");
		rd.forward(req, resp);
	}
}
