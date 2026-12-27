<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ユーザー登録画面</title>
</head>
<body>
<form action="UserInsertServlet" method="post">
<h3>ユーザー登録</h3>
<p><font color="red">${SQLerr }</font></p>
<p>ユーザーID</p>
<input type="text" name="user_id">
<p>パスワード</p>
<input type="text" name="user_password">
<p>ニックネーム</p>
<input type="text" name="user_nickname">
<p>年齢</p>
<input type="number" min="0" name="user_age">
<p>メールアドレス</p>
<input type="email" name="user_mail">
<br>
<p><input type="submit" value="登録"></p>
<br>
 
<a href="UserUpdate.jsp">ユーザー更新</a>
<br>
<!-- 
<a href="UserDeleteServlet">ユーザー削除</a>
<br>
-->
<a href="UserSelectServlet">ユーザー一覧</a>
<br>


</body>
</html>