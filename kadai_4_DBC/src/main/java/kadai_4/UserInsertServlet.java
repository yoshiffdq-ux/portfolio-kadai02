package kadai_4;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import Beans.User;
import DAO.UserDAO;

/**
 * Servlet implementation class MemberInsertServlet
 */
@WebServlet("/UserInsertServlet")
public class UserInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserInsertServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try (UserDAO dao = new UserDAO()){
			
			// リクエストパラメータを受け取る
			String uid = request.getParameter("user_id");
			String upassword = request.getParameter("user_password");
			String uname = request.getParameter("user_nickname");
			int uage = Integer.parseInt(request.getParameter("user_age"));
			String umail = request.getParameter("user_mail");
			
			// JavaBeansに格納する
			User u = new User();
			u.setUser_id(uid);
			u.setUser_password(upassword);
			u.setUser_nickname(uname);
			u.setUser_age(uage);
			u.setUser_mail(umail);


			// 商品一覧を表示するためproductへセット
			request.setAttribute("user", u);
			
			// DAOに挿入処理を依頼
			dao.insert(u);
			
		}catch(Exception e) {
			
			// すでに登録済みのIDの場合、エラーメッセージ表示
			request.setAttribute("SQLerr", "ユーザーIDが重複しています。");
			request.getRequestDispatcher("UserAdd.jsp").forward(request, response);
			return;

			//throw new ServletException(e);
		}
		

		// ユーザー一覧を表示するUserSelectServletへフォワード
		request.getRequestDispatcher("UserSelectServlet").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
