package kadai_4;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import Beans.User;
import DAO.UserDAO;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try(UserDAO dao = new UserDAO()){

			// DAOに検索処理を依頼 
			List<User> resultList = dao.select();
			// 検索結果をリクエスト属性へ格納
			request.setAttribute("userlist", resultList);

			// session要素追加
			HttpSession session = request.getSession();
			
			// ログイン時のIDとパスワードを取得し、String型の変数に一時保存
			String loginId = request.getParameter("login_user_id");
			String loginPassword = request.getParameter("login_user_password");

			if(loginId == "" || loginPassword == "") {
				// id、パスワードが未入力の場合
				request.setAttribute("errmsg", "「id」、「password」を入力してください。");
				RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
				rd.forward(request, response);
				return;
			}

			// 入力されたユーザーIDをsessionに保存する(出品者名に使用するため)
			session.setAttribute("loginId", request.getParameter("login_user_id"));			
			
			// セッションに保存されたIDとパスワードを取得
			for (User ul : resultList) {
				
				// 入力されたID、パスワードが一覧に登録されたセッションIDとログインIDとパスワードと一致するか
				if (ul.getUser_id().equals(loginId)) {
					
					if(ul.getUser_password().equals(loginPassword)) {
						// idとパスワードが一致した場合、商品一覧画面にRequestDispatcherからJSPに渡す。
						RequestDispatcher rd = request.getRequestDispatcher("ProductSelectServlet");
						rd.forward(request, response);
					}else {
						// idが一致してパスワードが不一致の場合
						request.setAttribute("errmsg", "「id」または「password」が違います。");
						RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
						rd.forward(request, response);
						
					}
				}
			}
		
		}catch(Exception e) {
			throw new ServletException(e);
		}
		
		// userlist内に一致するIDとパスワードがない場合、ログイン画面に戻す
		request.setAttribute("errmsg", "「id」または「password」が違います。");
		RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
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
