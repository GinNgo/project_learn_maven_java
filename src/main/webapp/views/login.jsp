<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<form action="login" method="post" class="form-login">
	<h2>Đăng nhập</h2>

	<!-- Thông báo lỗi -->
	<c:if test="${alert != null}">
		<div class="alert alert-danger">${alert}</div>
	</c:if>

	<!-- Username -->
	<div class="form-group">
		<div class="input-group">
			<span class="input-group-addon"><i class="fa fa-user"></i></span>
			<input type="text" name="username" placeholder="Tài khoản" class="form-control" required>
		</div>
	</div>

	<!-- Password -->
	<div class="form-group">
		<div class="input-group">
			<span class="input-group-addon"><i class="fa fa-lock"></i></span>
			<input type="password" name="password" placeholder="Mật khẩu" class="form-control" required>
		</div>
	</div>

	<!-- Submit -->
	<div class="form-group">
		<input type="submit" value="Đăng nhập" class="btn btn-primary btn-block">
	</div>

	<!-- Link chuyển sang đăng ký -->
	<div class="form-group text-center">
		<p>Chưa có tài khoản? 
			<a href="${pageContext.request.contextPath}/register" class="btn btn-link">Đăng ký ngay</a>
		</p>
	</div>
</form>
