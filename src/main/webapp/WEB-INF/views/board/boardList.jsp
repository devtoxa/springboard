<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="../includes/header.jsp"%>

<div class="container">
	<div>
		${count}
	</div>
	<table class="table table-hover">
		<thead>
			<tr>
				<th>번호</th>
				<th>제목</th>
				<th>작성자</th>
				<th>작성일</th>
				<th>조회수</th>
			</tr>
		</thead>
		<c:forEach var="board" items="${boards }">
			<tr>
				<td>${board.num }</td>
				<td><a href="view?num=${board.num}">${board.title }</a></td>
				<td>${board.writer }</td>
				<td><fmt:formatDate value="${board.regdate}"
						pattern="yyyy-MM-dd" /></td>
				<%-- <td>${board.regdate }</td> --%>
				<td>${board.hitcount }</td>
			</tr>
		</c:forEach>
	</table>
	<div class="container mt-3">
		<ul class="pagination">
			 <c:if test="${p.startPage  > p.blockPage}">
	  	     <li class="page-item"><a class="page-link" href="list?pageNum=${p.startPage-p.blockPage }&searchField=${p.searchField}&searchWord=${p.searchWord}">Previous</a></li>
	  	 </c:if>
			<c:forEach begin="${p.startPage }" end="${p.endPage }" var="i">
				<c:if test="${p.currentPage == i}">
					<li class="page-item active"><a class="page-link" href="#">${i}</a></li>
				</c:if>
				<c:if test="${p.currentPage != i}">
					<li class="page-item"><a class="page-link" href="list?pageNum=${i}">${i}</a></li>
				</c:if>
			</c:forEach>
		<!-- 다음 -->
		 <c:if test="${p.endPage   < p.totPage}">
			    <li class="page-item"><a class="page-link" href="list?pageNum=${p.endPage+1}">Next</a></li>
	  	</c:if>
		</ul>
		<form class="d-inline-flex" action="list">
			<select class="form-select" id="searchField" name="searchField">
				<option value="title">제목</option>
				<option value="writer">작성자</option>
			</select>
			<input type="text" class="form-control" id="searchWord" name="searchWord">
			<button type="submit" class="btn btn-success btn-sm">Search</button>
		</form>
	</div>

</div>
<%@ include file="../includes/footer.jsp"%>
