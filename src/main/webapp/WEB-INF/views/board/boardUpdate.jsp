<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="../includes/header.jsp"%>

<div class="container">
	<form method="post">
		<div class="form-group">
			<label for="title">제목:</label> <input type="text"
				class="form-control" id="title" placeholder="Enter title"
				name="title" value=${board.title }>
		</div>
		<div class="form-group">
			<label for="pwd">글쓴이:</label> <input type="text" class="form-control"
				id="writer" placeholder="Enter writer" name="writer"
				value="${board.writer }">
		</div>
		<div class="form-group">
			<label for="content">내용</label>
			<textarea class="form-control" rows="5" id="content" name="content">${board.content}</textarea>
		</div>
		<div class="form-group text-right">
			<button type="button" class="btn btn-primary btn-sm" id="btnUpdate">Update</button>
		</div>
		<input type="hidden" value="${board.num }" id="num" />
	</form>
</div>
<script>
	$("#btnUpdate").click(
			function() {
				dataVal = {
					"title" : $("#title").val(),
					"content" : $("#content").val(),
					"num" : $("#num").val()
				}
				console.log(dataVal);
				$.ajax({
					type : "PUT",
					url : "/board/update",
					contentType: "application/json;charset=utf-8",
					data : JSON.stringify(dataVal),
					success : function(resp) {
						console.log(resp);
						//alert(JSON.parse(resp))
						alert("수정성공");
					},
					error : function(e) {
						console.log(e);
						alert("수정 실패:" + e)
					}
				})
			})
</script>
<%@ include file="../includes/footer.jsp"%>