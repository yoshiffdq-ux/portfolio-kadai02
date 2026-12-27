package kadai_4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import Beans.User;

/**
 * Servlet implementation class UserRegisterServlet
 */
@WebServlet("/UserRegisterServlet")
public class UserRegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserRegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		User u = new User();
		
		u.setUser_id(request.getParameter("user_id"));
		u.setUser_password(request.getParameter("user_password"));
		u.setUser_nickname(request.getParameter("user_nickname"));
		u.setUser_age(Integer.parseInt(request.getParameter("user_age")));
		u.setUser_mail(request.getParameter("user_mail"));
		
		
		request.setAttribute("user", u);
		
		
		/*session要素追加*/
		HttpSession session = request.getSession();
		
		// セッションIDの取得
		u.setSession_id(session.getId());
		session.setAttribute("sessionId", u.getSession_id());
		
		
		List<User> userlist = (List<User>)session.getAttribute("userlist");
		if (userlist == null) {
			userlist = new ArrayList<User>();
		}
		userlist.add(u);
		session.setAttribute("userlist", userlist);
		
		// RequestDispatcherからJSPに渡す。
		RequestDispatcher rd = request.getRequestDispatcher("UserList.jsp");
		rd.forward(request, response);
		
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
