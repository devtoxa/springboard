<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.1/dist/css/bootstrap.min.css">
<script
	src="https://cdn.jsdelivr.net/npm/jquery@3.6.0/dist/jquery.slim.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.1/dist/js/bootstrap.bundle.min.js"></script>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<title>Insert title here</title>
</head>
<body>
	<div class="jumbotron text-center" style="margin-bottom: 0">
		<h1>Spring Board</h1>
	</div>
	<nav class="navbar navbar-expand-sm bg-secondary navbar-dark mb-3">
		<div class="container">
			<!--왼쪽 -->
			<ul class="navbar-nav mr-auto">
				<li class="nav-item"><a class="navbar-brand" href="/home">홈</a>
				<li class="nav-item">
					<a class="navbar-brand" href="/board/list">리스트</a>
				<li class="nav-item">
					<c:choose>
						<c:when test="${not empty sessionScope.sMember }">
							<a class="navbar-brand" href="/board/insert">글쓰기</a>
						</c:when>
					</c:choose>
				</li>


			</ul>
			<!-- 오른쪽 -->
			<ul class="navbar-nav">
				<c:choose>
					<c:when test="${empty sessionScope.sMember }">
						<li class="nav-item"><a class="navbar-brand"
							href="/member/join">회원가입</a></li>
						<li class="nav-item"><a class="navbar-brand"
							href="/member/login">로그인</a></li>
					</c:when>
					<c:when test="${not empty sessionScope.sMember }">
						<li class="nav-item"><a class="navbar-brand"
							href="/member/update">회원수정</a></li>
						<li class="nav-item"><a class="navbar-brand"
							href="/member/logout">로그아웃(${sessionScope.sMember.id })</a></li>

					</c:when>
				</c:choose>
			</ul>
		</div>
	</nav>