package kadai_4;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import DAO.ProductDAO;

/**
 * Servlet implementation class MemberDeleteServlet
 */
@WebServlet("/ProductDeleteServlet")
public class ProductDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProductDeleteServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try(ProductDAO dao = new ProductDAO()){
			// リクエストパラメータを受け取る
			String pid = request.getParameter("product_code");
			// DAOに削除処理を依頼 
			dao.delete(pid);
			
			if(dao.delete(pid) == 0) {

				// 削除するIDがないの場合、エラーメッセージ表示
				request.setAttribute("SQLerr", "削除する商品番号がありません。");
				request.getRequestDispatcher("ProductSelectServlet").forward(request, response);
				return;

			}
		}catch(Exception e) {

			throw new ServletException(e);
		}
		// 検索結果を表示するlist.jspへフォワード
		request.getRequestDispatcher("ProductSelectServlet").forward(request, response);
	}

	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
