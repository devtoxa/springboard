<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="../includes/header.jsp"%>
<div class="container mt-3">
	<form id="frm">
		<div class="row">
			<div class="col mb-3">
				<label for="id">id:</label> <input type="text" class="form-control"
					id="id" placeholder="Enter Userid" name="id">
			</div>
			<div class="col mb-3 align-self-end">
				<span id="loginCheck"></span>
			</div>
		</div>
		<div class="mb-3">
			<label for="password">Password:</label> <input type="password"
				class="form-control" id="password" placeholder="Enter password"
				name="password">
		</div>
		<div class="mt-3">
			<button type="button" class="btn btn-primary" id="btnLogin">로그인</button>
		</div>
	</form>
</div>
<script>
	$("#btnLogin").click(function() {
		let data = {
			id : $("#id").val(),
			password : $("#password").val(),
		}
		$.ajax({
			type : "post",
			url : "/member/login",
			contentType : "application/json;charset=utf-8",
			data : JSON.stringify(data)
		//id, name, password,addr
		}).done(function(resp) {
			if (resp == "no") {
				alert("회원이 아닙니다. 회원가입 하세요")
				location.href = "/member/join";
			}
			if (resp == "success") {
				alert("로그인 성공");
				location.href = "/board/list"
			} else if (resp == "fail") {
				alert("비밀번호를 확인하세요");
				$("#loginCheck").html("<b>비밀번호를 확인하세요</b>");
				//$("#id").val("");
				$("#password").val("");
			}
		}).fail(function(e) {
			alert("로그인 실패 :" + e);
		})
	})
</script>







<%@ include file="../includes/footer.jsp"%>