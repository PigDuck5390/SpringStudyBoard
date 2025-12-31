<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>메인</title>
<link rel="stylesheet" href="/css/main.css">
<link rel="shortcut icon" href="/images/favicon.ico">
</head>
<body>
	<div class="main-container">
		<div class="main-card">
			<h1 class="main-title">어서오게시판</h1>
			<hr class="divider">
			
			<div class="main-btn">
				<form action="/login" method="get">
					<button class="btn login">로그인</button>
				</form>
				<form action="/regist" method="get">
					<button class="btn regist">회원가입</button>
				</form>
			</div>
		</div>
	</div>
</body>
</html>