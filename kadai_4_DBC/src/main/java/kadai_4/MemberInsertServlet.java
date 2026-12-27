package kadai_4;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import Beans.Member;

/**
 * Servlet implementation class MemberInsertServlet
 */
@WebServlet("/MemberInsertServlet")
public class MemberInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MemberInsertServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try (MemberDAO dao = new MemberDAO()){
			
			// リクエストパラメータを受け取る
			String mid = request.getParameter("mid");
			String nam = request.getParameter("nam");
			String birth = request.getParameter("birth");
			int sex = Integer.parseInt(request.getParameter("sex"));
			
			// JavaBeansに格納する
			Member mb = new Member();
			mb.setMid(mid);
			mb.setNam(nam);
			mb.setBirth(birth);
			mb.setSex(sex);
			
			// DAOに挿入処理を依頼
			dao.insert(mb);
			
		}catch(Exception e) {
			throw new ServletException(e);
		}
		// 実行結果を表示するcompletelist.jspへフォワード
		request.getRequestDispatcher("complete.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
