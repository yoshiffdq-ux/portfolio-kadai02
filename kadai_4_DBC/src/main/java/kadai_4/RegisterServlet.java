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

import Beans.Product;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		// productBeansにセット
		Product product = new Product();
		product.setProduct_name(request.getParameter("product_name"));
		product.setProduct_code(request.getParameter("product_code"));
		product.setPrice(Integer.parseInt(request.getParameter("price")));
		product.setProduct_maker(request.getParameter("product_maker"));
		product.setSize(request.getParameter("size"));
		product.setBonus(request.getParameter("bonus").equals("0"));
		product.setSeller(request.getParameter("seller"));
		
		/*session要素追加*/
		//HttpSession session = request.getSession();
		List<Product> productlist = (List<Product>)session.getAttribute("productlist");
		if (productlist == null) {
			productlist = new ArrayList<Product>();
		}
		
		// 出品者の情報を登録
		//product.setSeller((String)session.getAttribute("seller"));

		request.setAttribute("product", product);
		
		productlist.add(product);
		session.setAttribute("productlist", productlist);
		
		
		
		request.setAttribute("productlist",productlist); //消すならregister-outも変更
		
		RequestDispatcher rd = request.getRequestDispatcher("register-out.jsp");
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
