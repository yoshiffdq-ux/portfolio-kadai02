<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>商品削除</title>
</head>
<body>
<form action="ProductDeleteServlet" method="post">
<h3>商品削除</h3>
<p><font color="red">${SQLerr }</font></p>
<p>商品コード</p>
<input type="text" name="product_code">

<p><input type="submit" value="削除"></p>
</form>

<br>
<a href="ProductUpdateServlet">商品更新</a>
<br>
<a href="ProductDeleteServlet">商品削除</a>
<br>
<a href="ProductSelectServlet">商品一覧</a>
<br>
<a href="index.jsp">ログイン画面へ</a>


</body>
</html>