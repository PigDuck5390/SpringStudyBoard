<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="/css/board-write.css">
<link rel="shortcut icon" href="/images/favicon.ico">
<title>글 작성</title>
</head>
<body>
	<div class="write-container">
		<h1 class="write-title">글 작성</h1>
		<hr class="write-divider">
		
		<form action="/write" method="post" class="write-form"
		enctype="multipart/form-data">
			<div class="input-group">
				<input 
				class="write-input"
				name="title" 
				placeholder="제목" 
				required/>
			</div>
			<div class="input-group">
				<textarea 
				class="write-textarea"
				name="text" 
				placeholder="내용" 
				required></textarea>
			</div>
			<div class="input-group">
        		<input type="file"
               	name="files"
               	multiple
               	accept="image/*,video/*">
    		</div>
			<div class="write-action">
				<button 
				class="write-btn"
				type="submit"
				onclick="return confirm('등록되었습니다');">
				등록
				</button>
			</div>
			<a href="/board/list">돌아가기</a>
			
		</form>
	</div>
</body>
</html>


