<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.*" %>
<%@ page import="Beans.Product" %> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>商品一覧</title>
</head>
<body>
    <h1>登録済み商品一覧</h1>
    <p><font color="red">${SQLerr }</font></p>
    <%
        List<Product> productlist = (ArrayList<Product>)request.getAttribute("productlist");
	    Product p;
        if (productlist == null || productlist.isEmpty()) {
    %>
        <p>登録されている商品はまだありません。</p>
    <%
        } else {
    %>
    
		<table border = "1">
			<tr>
				<th></th>
				<th>商品コード</th>
				<th>商品名</th>
				<th>値段</th>
				<th>メーカー</th>
				<th>梱包時サイズ</th>
				<th>特典</th>
				<th>出品者</th>
			</tr>
	
<%	
		for(int i = 0; i < productlist.size(); i++){
			p = productlist.get(i);
%>
			<tr>
	<form  action="BranchServlet" method="post">

				<td><input type="radio" name="product_code" value="<%= p.getProduct_code() %>"></td>
				<td><%= p.getProduct_code() %></td>
				<td><%= p.getProduct_name() %></td>
				<td><%= p.getPrice() %></td>
				<td><%= p.getProduct_maker() %></td>
				<td><%= p.getSize() %></td>
				<td><%= p.getBonus() == 1 ? "有" : "無" %></td>
				<td><%= p.getSeller() %></td>
			</tr>
<%						
		}
	}
%>
		</table> 
	<br>
    <a href="register-in.jsp">新規商品登録</a>
	<p><input type="submit" name="branch" value="商品更新"></p>
	<p><input type="submit" name="branch" value="商品削除"></p>

	<a href="LogoutServlet">ログアウト</a>
	</form>
	
</body>
</html>