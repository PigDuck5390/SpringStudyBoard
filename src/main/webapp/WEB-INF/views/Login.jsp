<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인</title>
<link rel="stylesheet" href="/css/login.css">
<link rel="shortcut icon" href="/images/favicon.ico">
</head>
<body>
	<div>
		<h1>로그인</h1>
		<form action="/login" method="POST">
			<input id="username" name="id" type="text" placeholder="아이디">
			<input id="password" name="pw" type="password" placeholder="비밀번호">
			<button>로그인</button>
		</form>
		<a href="/regist">아직 아이디가 없다고?</a>
	</div>
</body>
</html>