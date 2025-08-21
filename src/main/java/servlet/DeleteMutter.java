package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.MutterFileManager;
import model.User;

@WebServlet("/DeleteMutter")
public class DeleteMutter extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		User loginUser = (User) session.getAttribute("loginUser");
		
		if (loginUser == null) {
			response.sendRedirect("index.jsp");
			return;
		}
		
		String mutterId = request.getParameter("mutterId");
		
		if (mutterId != null) {
			System.out.println("削除処理開始: ID=" + mutterId + ", User=" + loginUser.getName());
			boolean result = MutterFileManager.deleteMutter(mutterId, loginUser.getName());
			System.out.println("削除結果: " + result);
		}
		
		response.sendRedirect("Main");
	}
}