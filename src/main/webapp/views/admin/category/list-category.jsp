<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/views/common/header.jsp" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="d-flex justify-content-between">
	<h2>Danh sách Category</h2>
	<a href="<c:url value='/admin/category/add'/>" class="btn btn-sm btn-primary align-content-center">Thêm</a>
</div>
<table class="table table-striped table-bordered text-center align-middle">
    <thead class="table-dark">
        <tr>
            <th>#</th>
            <th>Icon</th>
            <th>Tên Category</th>
            <th>Hành động</th>
        </tr>
    </thead>
    <tbody>
    <c:choose>
        <c:when test="${empty cateList}">
            <tr>
                <td colspan="4" class="text-center text-muted">
                    Không có category nào!
                </td>
            </tr>
        </c:when>
        <c:otherwise>
            <c:forEach items="${cateList}" var="cate" varStatus="STT">
                <tr>
                    <td>${STT.index+1}</td>
                    <c:url value="/uploads/${cate.icon}" var="imgUrl" />
                    <td>
                        <img height="60" width="80" class="img-thumbnail" src="${imgUrl}" />
                    </td>
                    <td>${cate.catename}</td>
                    <td>
                        <a href="<c:url value='/admin/category/edit?id=${cate.cateid}'/>" class="btn btn-sm btn-primary">Sửa</a>
                        <a href="<c:url value='/admin/category/delete?id=${cate.cateid}'/>" class="btn btn-sm btn-danger">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
        </c:otherwise>
    </c:choose>
</tbody>

</table>

<%@ include file="/views/common/footer.jsp" %>
