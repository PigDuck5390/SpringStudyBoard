<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="/css/board-list.css">
<link rel="shortcut icon" href="/images/favicon.ico">
<title>게시판</title>
</head>
<body>
	<div class="board-container">
		<div class="board-header">
			<a href="/">메인화면</a>
			
			<c:if test="${not empty sessionScope.user}">
				<div class="user-info">				
					<span>사용자: ${sessionScope.user.id}</span>
					<a href="/logout" class="board-link">로그아웃</a>
				</div>
			</c:if>	
		</div>
		
			<div class="board-title-row">
				<h1 class="board-title">글</h1>
				<c:if test="${sessionScope.user.id != null}">
					<a href="/board/write" class="write-btn">글 작성</a>		
				</c:if>
			</div>
		<hr class="board-divider">
		
		<ul class="board-subtitle">
		    <c:forEach items="${boardlist}" var="board">
		        <li class="board-item">
		            <a href="/board/detail?bid=${board.bid}" class="board-item-link">
		                <span class="board-id">
		                    <c:out value="${board.bid}" />.
		                </span>
		
		                <span class="board-text">
		                    <c:out value="${board.title}" />
		                </span>
		                <span class="board-date">
		                    작성일: ${board.createdAtStr}
		                </span>
		            </a>
		        </li>
		    </c:forEach>
		</ul>

		<a href="/ss">X출입금지X</a>
	</div>
	
	
	
</body>
</html>
