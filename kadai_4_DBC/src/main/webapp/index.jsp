<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="Beans.User" %> 

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ログイン画面</title>
</head>
<body>
<form action="LoginServlet" method="post">
<p>ログイン</p>
<br>
<p><font color="red"> ${errmsg }</font></p>
<p>ユーザーID</p>
<input type="text" name="login_user_id">
<p>パスワード</p>
<input type="password" name="login_user_password">


<p><input type="submit" value="ログイン"></p>
</form>
<form action="UserAdd.jsp" method="post">
<p><input type="submit" value="ユーザー登録"></p>
</form>
<br>
<button onclick="window.close()">終了</button>

</body>
</html>