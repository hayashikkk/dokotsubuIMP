<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.User,model.Mutter,java.util.List" %>
<%
//セッションスコープに保存されたユーザー情報を取得
User loginUser = (User)session.getAttribute("loginUser");
//アプリケーションスコープに保存されたつぶやきリストを取得
List<Mutter> mutterList =(List<Mutter>)application.getAttribute("mutterList");
//リクエストスコープに保存されたエラーメッセージを取得
String errorMsg = (String)request.getAttribute("errorMsg");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>どこつぶ</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<h1>どこつぶメイン</h1>
<div class="user-info">
<%= loginUser.getName()  %>さん、ログイン中
<a href="Logout">ログアウト</a>
</div>
<p><a href="Main">更新</a></p>
<form action="Main" method="post">
<input type="text" name="text">
<input type="submit" value="つぶやく">
</form>
<% if (errorMsg != null) { %>
<p class="error"><%= errorMsg %></p>
<% } %>
<% for (Mutter mutter : mutterList) {%>
<div class="mutter">
<div class="mutter-content">
<%= mutter.getUserName() %> : <%= mutter.getText() %>
</div>
<% if (loginUser.getName().equals(mutter.getUserName())) { %>
<div class="mutter-actions">
<form action="DeleteMutter" method="post" style="display: inline;">
<input type="hidden" name="mutterId" value="<%= mutter.getId() %>">
<input type="submit" value="削除" class="delete-btn" onclick="return confirm('この投稿を削除しますか？')">
</form>
</div>
<% } %>
</div>
<% } %>
</body>
</html>