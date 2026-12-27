<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>商品更新</title>
</head>
<body>
<form action="ProductUpdateServlet" method="post">
<h3>商品更新</h3>
<p><font color="red">${SQLerr }</font></p>
<p>商品名</p>
<input type="text" name="product_name">
<p>商品コード</p>
<input type="text" name="product_code" value=${product_code } readonly>
<p>値段</p>
<input  type="number" min="0" name="price">
<p>メーカー</p>
<input type="text" name="product_maker">
<p>梱包時サイズ</p>
<select name="size">
	<option>S</option>
	<option>M</option>
	<option>L</option>
	<option>LL</option>
</select>
<p>特典</p>
<input type="radio" name="bonus" value="0">有
<input type="radio" name="bonus" value="1" checked>無
 
<label for="seller" style="display: none;">
<input type="text" name="seller" value=${loginId }>
</label>

<p><input type="submit" value="更新"></p>
</form>

<br>
<a href="ProductSelectServlet">商品一覧</a>
<br>
<a href="LogoutServlet">ログアウト</a>


</body>
</html>