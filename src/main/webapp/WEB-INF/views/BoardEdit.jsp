<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글 수정</title>
<link rel="stylesheet" href="/css/board-edit.css">
<link rel="shortcut icon" href="/images/favicon.ico">
</head>
<body>

    <div class="edit-container">
        <h1 class="edit-title">글 수정</h1>

        <form action="/board/update" method="POST" class="edit-form">
            <input type="hidden" name="bid" value="${board.bid}">

            <input
                class="edit-input"
                name="title"
                type="text"
                placeholder="수정할 제목"
                value="${board.title}" />

            <input
                class="edit-input edit-text"
                name="text"
                type="text"
                placeholder="수정할 내용"
                value="${board.text}" />

            <button type="submit" class="edit-btn">수정</button>
        </form>
    </div>

</body>
</html>
