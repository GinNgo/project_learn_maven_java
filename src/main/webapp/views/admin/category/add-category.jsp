<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/views/common/header.jsp" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<div class="d-flex justify-content-between">
	<h2>Thêm Category</h2>
	
</div>
<form action="add" method="post" enctype="multipart/form-data" class="mt-4">
    <div class="mb-3">
        <label for="catename" class="form-label">Tên danh mục:</label>
        <input type="text" class="form-control" id="catename" name="name" 
               placeholder="Nhập tên danh mục" required>
    </div>

    <div class="mb-3">
        <label for="icon" class="form-label">Ảnh đại diện:</label>
        <input class="form-control" type="file" id="icon" name="icon" accept="image/*">
    </div>

    <button type="submit" class="btn btn-success">Thêm</button>
     <a href="${pageContext.request.contextPath}/admin/category/list" 
       class="btn btn-secondary">Hủy</a>
</form>

<%@ include file="/views/common/footer.jsp" %>