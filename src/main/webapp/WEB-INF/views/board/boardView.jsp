<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="../includes/header.jsp"%>
<div class="container">
	<input type="hidden" name="num" id="num" value="${board.num }" />
	<table class="table table-hover">
		<tr>
			<th>번호</th>
			<td>${board.num }</td>
			<th>제목</th>
			<td>${board.title }</td>
		</tr>
		<tr>
			<th>조회수</th>
			<td>${board.hitcount }</td>
			<th>작성일</th>
			<td><fmt:formatDate value="${board.regdate}"
					pattern="yyyy-MM-dd" /></td>
		</tr>
		<tr>
			<th>작성자</th>
			<td colspan="3">${board.writer }</td>
		</tr>
		<tr>
			<th>내용</th>
			<td colspan="3">${board.content }</td>
		</tr>
		<tr>

		</tr>
	</table>
	<div class="container mt-3">
		<c:choose>
			<c:when test="${sessionScope.sMember.id eq board.writer }">
				<button type="button" class="btn btn-primary"
					onclick="location.href='/board/update/${board.num}'">수정</button>
				<button type="button" class="btn btn-secondary" id="btnDelete">삭제</button>
			</c:when>
		</c:choose>
	</div>
	<div class="container mt-3">
		<c:choose>
			<c:when test="${not empty sessionScope.sMember }">
			<label for="msg">msg:</label>
				<textarea class="form-control" id="msg" name="msg"
					placeholder="Content goes here" rows=5></textarea>
				<button class="btn btn-success btn-sm mt-3" id="btnComment">Comment
					Write</button>
			</c:when>
		</c:choose>
		<div class="mt-3">
			Comment(<span class="cntSpan"></span>)
		</div>
		<div id="result"></div>

	</div>
	<script>
		const fdel = function(cnum){
			alert(cnum);
			$.ajax({
				type:"DELETE",
				url : "/reply/delete/${board.num }/"+cnum
			}).done(function(resp){
				alert(resp+"번 삭제 성공");
				init();
			}).fail(function(e) {
				alert('댓글 삭제 실패 :' + e);
			})
		}
		const init = function() {
			//c-list
			$.ajax({
				type : 'get',
				url : '/reply/commentList/${board.num}'
			}).done(function(resp) {
				//alert(resp)
				let str = "";
				$.each(resp.carr, function(key, val){
					str += "["+val.userid+"] ";
					str += val.content+"<small> (";
					str += val.regdate + ")</small>"//문자열로 return
					if ('${sessionScope.sMember.id}' == val.userid ){
						console.log('${sessionScope.sMember.id}')
						str += " <a href='javascript:fdel("+val.cnum+")'>[삭제]</a><br>";
					}else{
						str+="<br>";
					}
				})
				$(".cntSpan").html(resp.count)
				$("#result").html(str)
			}).fail(function(e) {
				alert('댓글 보기 실패 :' + e)
			})
			
		}


		$("#btnComment").click(function() {
			if ($("#msg").val() == "") {
				alert("댓글 내용 입력하세요")
				return;
			}
			const dataVal = {
				bnum : $("#num").val(),
				content : $("#msg").val()
			}
			$.ajax({
				type : "POST",
				url : "/reply/commentInsert", // REST
				data : JSON.stringify(dataVal),
				contentType : "application/json;charset=utf-8",
				success : function(resp) {
					alert("댓글 추가 성공" + resp);
					location.href = "/board/view?num=" + dataVal.bnum;
				},
				error : function(e) {
					console.log(e);
					alert("댓글 추가 실패" + e);
				}
			})
		})
		$("#btnDelete").click(function() {
			if (!confirm("정말 삭제할까요?")) {
				return false;
			}
			$.ajax({
				type : "DELETE",
				url : "/board/delete/${board.num}", // REST
				success : function(resp) {
					console.log(resp);
					alert(resp + "번 삭제 성공");
					location.href = "/board/list";
				},
				error : function(e) {
					console.log(e);
					alert("error" + e);
				}
			})

		})
		init();
	</script>
</div>
<%@ include file="../includes/footer.jsp"%>
