package kadai_4;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import Beans.Product;
import DAO.ProductDAO;

/**
 * Servlet implementation class BranchServlet
 */
@WebServlet("/BranchServlet")
public class BranchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BranchServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// セッション要素追加
		HttpSession session = request.getSession();
		
		// リクエストパラメータを受け取る
		String loginId = (String)session.getAttribute("loginId");
		String pid = request.getParameter("product_code");
		String branch = request.getParameter("branch");
		
		if(pid == null) {
			// 商品が未選択の場合、エラーメッセージ表示
			request.setAttribute("SQLerr", "商品を選択してください。");
			request.getRequestDispatcher("ProductSelectServlet").forward(request, response);
			return;					
			
		}

		// ログインユーザーが出品者と同じか判定するための処理
		try(ProductDAO dao = new ProductDAO()){
			
			// DAOに検索処理を依頼 
			List<Product> resultList = dao.selectPid(pid);
						
			if(!resultList.get(0).getSeller().equals(loginId)) { // 頭に'!'を付けると否定になる
				// 出品者とログインIDが違う場合、エラーメッセージ表示
				request.setAttribute("SQLerr", "出品者と違うため更新・削除できません。");
				request.getRequestDispatcher("ProductSelectServlet").forward(request, response);
				return;					
			}			
		}catch(Exception e) {

			throw new ServletException(e);
		}
				
		if(branch.equals("商品更新")) {
			// 商品更新へフォワードする
			request.setAttribute("product_code", pid);
			request.getRequestDispatcher("register-update.jsp").forward(request, response);
			
		}else if(branch.equals("商品削除")) {
			// 商品削除へフォワードする
			request.setAttribute("product_code", pid);
			request.getRequestDispatcher("ProductDeleteServlet").forward(request, response);
			
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
