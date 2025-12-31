<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글 상세</title>
<link rel="stylesheet" href="/css/board-detail.css">
<link rel="shortcut icon" href="/images/favicon.ico">
</head>
<body>
	<div class="detail-container">
		<h1 class="detail-title">
			제목:
			<c:out value="${boardDetail.title}" />
		</h1>
		<div class="detail-meta">
			<span class="detail-writer">
				작성자: 
				<c:out value="${boardDetail.id}" />
			</span>
			<span class="detail-date">
    			작성일: ${createdAtStr}
			</span>
			
			
			<c:if test="${sessionScope.user.id == boardDetail.id }">
				<div class="detail-actions">				
					<a href="/board/edit?bid=${boardDetail.bid}"
					class="detail-link">
						<button type="button" class="detail-btn edit">수정</button>				
					</a>
					
					<form 
					action="/board/delete" 
					method="post" 
					style="display:inline"
					class="inlne-form">
						<input type="hidden" name="bid" value="${boardDetail.bid}" />
						<button type="submit" class="detail-btn delete">삭제</button>				
					</form>
				</div>
			</c:if>
			
		</div>
		
		<hr class="detail-divider">
		
		<div class="detail-content">
			<c:out value="${boardDetail.text}" />
		</div>
		<c:if test="${not empty files}">
		    <div class="attach-wrap">
		        <c:forEach var="f" items="${files}">
		            <c:choose>
		                <c:when test="${f.fileType != null && f.fileType.startsWith('image')}">
		                    <img src="${f.filePath}" class="attach-img">
		                </c:when>
		
		                <c:when test="${f.fileType != null && f.fileType.startsWith('video')}">
		                    <video controls class="attach-video">
		                        <source src="${f.filePath}">
		                    </video>
		                </c:when>
		
		                <c:otherwise>
		                    <a href="${f.filePath}">${f.originName}</a>
		                </c:otherwise>
		            </c:choose>
		        </c:forEach>
		    </div>
		</c:if>
		
		
		<hr class="detail-divider">
		
		<div class="comment-section">
			<h3 class="comment-title">댓글</h3>
			
			<form 
			action="/comment/write" 
			method="post" 
			class="comment-form">
				<input type="hidden" name="bid" value="${boardDetail.bid}" /> 
				<input name="cmtext" placeholder="댓글 입력" 
				class="comment-input"/>
				<button class="comment-btn">등록</button>
			</form>
		</div>
		<div class="comment-list">
			<c:forEach var="c" items="${comments}">
				<div class="comment-item">
					<span class="comment-writer">
						<b><c:out value="${c.id}" /></b> 
					</span>
					<span class="comment-text">					
						<c:out value="${c.cmtext}" />
					</span>
					<c:if test="${sessionScope.user.id == c.id}">
						<form action="/comment/delete" method="post" class="comment-delete-form">
							<input type="hidden" name="cid" value="${c.cid}">
							<input type="hidden" name="bid" value="${boardDetail.bid}">
							<button class="comment-delete-btn">삭제</button>						
						</form>
					</c:if>
				</div>
			</c:forEach>
		</div>
		
		<div class="detail-footer">
			<a href="/board/list" class="detail-link">
				<button class="detail-btn back">목록</button>
			</a>
		</div>
	</div>
</body>
</html>