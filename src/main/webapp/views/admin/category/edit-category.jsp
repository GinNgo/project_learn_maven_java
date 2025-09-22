<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/views/common/header.jsp" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:url value="/admin/category/edit" var="edit"></c:url>
<h2>Chỉnh sửa Category</h2>
<form role="form" action="${edit}" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="${cate.cateid }">

    <div class="form-group  mb-2">
        <label>Tên danh mục:</label>
        <input type="text" class="form-control"
               value="${cate.catename }" name="name" required />
    </div>

    <div class="form-group  mb-2">
         <c:url value="/uploads/${cate.icon}" var="imgUrl" />
        <img class="img-thumbnail mb-2" width="100px" src="${imgUrl}" alt="Ảnh hiện tại"><br>
        <label>Ảnh đại diện mới</label>
        <input type="file" class="form-control" name="icon" />
    </div>

    <button type="submit" class="btn btn-success">Cập nhật</button>
    <a href="<c:url value='/admin/category/list'/>" class="btn btn-secondary">Hủy</a>
</form>
<%@ include file="/views/common/footer.jsp" %>