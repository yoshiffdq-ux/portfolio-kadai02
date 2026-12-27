package kadai_4;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import Beans.Product;
import DAO.ProductDAO;

/**
 * Servlet implementation class MemberInsertServlet
 */
@WebServlet("/ProductUpdateServlet")
public class ProductUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProductUpdateServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try (ProductDAO dao = new ProductDAO()){
			
			// ログインIDを出品者で使用するため、session要素追加
			HttpSession session = request.getSession();
			
			// リクエストパラメータを受け取る
			String pid = request.getParameter("product_code");
			String pname = request.getParameter("product_name");
			int price = Integer.parseInt(request.getParameter("price"));
			String pmaker = request.getParameter("product_maker");
			String size = request.getParameter("size");
			int bonus = Integer.parseInt(request.getParameter("bonus"));
			String seller = (String)session.getAttribute("loginId");

						
			// JavaBeansに格納する
			Product pr = new Product();
			pr.setProduct_code(pid);
			pr.setProduct_name(pname);
			pr.setPrice(price);
			pr.setProduct_maker(pmaker);
			pr.setSize(size);
			pr.setBonus(bonus);
			pr.setSeller(seller);

			// 商品一覧を表示するためproductへセット
			request.setAttribute("product", pr);

				
			// DAOに挿入処理を依頼
			dao.update(pr);
				
			if(dao.update(pr) == 0) {
	
				// 未登録IDの場合、エラーメッセージ表示
				request.setAttribute("SQLerr", "更新する商品番号がありません。");
				request.getRequestDispatcher("register-update.jsp").forward(request, response);
				return;
					
			}

			
		}catch(Exception e) {
			
			throw new ServletException(e);
		}
		

		// 商品一覧を表示するProductSelectServletへフォワード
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
