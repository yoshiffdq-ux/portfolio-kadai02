package kadai_4;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import Beans.Product;
import DAO.ProductDAO;

/**
 * Servlet implementation class MemberSelectServlet
 */
@WebServlet("/ProductSelectServlet")
public class ProductSelectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProductSelectServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try(ProductDAO dao = new ProductDAO()){
			// リクエストパラメータを受け取る
			//String pid = request.getParameter("pid");
			// DAOに検索処理を依頼 
			List<Product> resultList = dao.select();
			// 検索結果をリクエスト属性へ格納
			request.setAttribute("productlist", resultList);
		}catch(Exception e) {
			throw new ServletException(e);
		}
		// 検索結果を表示するlist.jspへフォワード
		request.getRequestDispatcher("productlist-out.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
