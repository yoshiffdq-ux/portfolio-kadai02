<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="Beans.User" %> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ユーザー情報確認画面</title>
</head>
<body>

<h1>登録済みユーザー情報一覧</h1>
    <%
        List<User> userlist = (List<User>) request.getAttribute("userlist");
        if (userlist == null || userlist.isEmpty()) {
    %>
        <p>登録されているユーザー情報はまだありません。</p>
    <%
        } else {
    %>
        <table border="1">
            <tr>
                <th>ユーザーID</th><th>パスワード</th><th>ニックネーム</th><th>年齢</th><th>メールアドレス</th>
            </tr>
            <% for (User u : userlist) { %>
                <tr>
                <td><%= u.getUser_id() %></td>
                <td><%= u.getUser_password() %></td>
                <td><%= u.getUser_nickname() %></td>
                <td><%= u.getUser_age() %></td>
                <td><%= u.getUser_mail() %></td>
                </tr>
            <% } %>
        </table>
    <%
        }
    %>
    <a href="UserAdd.jsp">ユーザー登録</a>
    <br>
    <a href="index.jsp">ログイン画面へ</a>


</body>
</html>