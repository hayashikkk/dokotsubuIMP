<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
String errorMsg = (String)request.getAttribute("errorMsg");
String successMsg = (String)request.getAttribute("successMsg");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>どこつぶ - ユーザー登録</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<h1>どこつぶユーザー登録</h1>

<% if (errorMsg != null) { %>
<p class="error"><%= errorMsg %></p>
<% } %>

<% if (successMsg != null) { %>
<p class="success"><%= successMsg %></p>
<a href="index.jsp">ログイン画面へ</a>
<% } else { %>

<form action="Register" method="post">
ユーザー名:<input type="text" name="name" required><br><br>
パスワード:<input type="password" name="pass" required><br><br>
<input type="submit" value="登録">
</form>

<p><a href="index.jsp">ログイン画面に戻る</a></p>

<% } %>

</body>
</html>