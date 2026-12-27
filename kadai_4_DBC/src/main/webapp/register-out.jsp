<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>登録確認画面</title>
</head>
<body>
以下の内容で登録しました。
<p>商品名:
${ product.product_name }</p>
<p>商品コード:
${ product.product_code }</p>
<p>値段:
${ product.price }</p>
<p>メーカー:
${ product.product_maker }</p>
<p>梱包時サイズ:
${ product.size }</p>
<p>特典:
${ product.bonus ? "あり" : "なし" }
</p>
<p>出品者:
${ product.seller }</p>

<a href="register-in.jsp">商品登録</a>
<a href="productlist-out.jsp">商品一覧</a>

</body>
</html>