<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="/css/login.css">
<link rel="shortcut icon" href="/images/favicon.ico">
<title>회원가입</title>
</head>
<body>
	<div>
		<h1>회원가입</h1>
		<form action="/regist" method="POST">
			<input id="userid" name="id" type="text" placeholder="아이디" />
			<input id="password" name="pw" type="text" placeholder="비밀번호" />
			<input id="username" name="name" type="text" placeholder="카드번호 16자리를 입력해주세요. 급해요"/>
			<button>회원가입</button>
		</form>
		<a href="/login">이미 아이디가 있다고?</a>
	</div>
</body>
</html>
<script>
    function numberMaxLength(e){
        if(e.value.length > e.maxLength){
            e.value = e.value.slice(0, e.maxLength);
        }
    }
</script>