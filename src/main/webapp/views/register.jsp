<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Tạo tài khoản mới</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <script>
        // Hàm kiểm tra mật khẩu
        function validateForm() {
            const password = document.getElementById("password").value;
            const repassword = document.getElementById("repassword").value;

            if (password !== repassword) {
                alert("Mật khẩu nhập lại không khớp!");
                return false; // ngăn không cho submit
            }
            return true;
        }
    </script>
</head>
<body>
    <div class="container">
        <h2>Tạo tài khoản mới</h2>

        <!-- Hiển thị thông báo lỗi từ server -->
        <c:if test="${alert != null}">
            <div class="alert alert-danger">${alert}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register" 
              method="post" 
              onsubmit="return validateForm();">

            <!-- Username -->
            <div class="form-group">
                <label for="username">Tài khoản</label>
                <input type="text" id="username" name="username" class="form-control" required>
            </div>

            <!-- Full Name -->
            <div class="form-group">
                <label for="fullname">Họ và tên</label>
                <input type="text" id="fullname" name="fullname" class="form-control" required>
            </div>

            <!-- Email -->
            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" id="email" name="email" class="form-control" required>
            </div>

            <!-- Phone -->
            <div class="form-group">
                <label for="phone">Số điện thoại</label>
                <input type="text" id="phone" name="phone" class="form-control">
            </div>

            <!-- Password -->
            <div class="form-group">
                <label for="password">Mật khẩu</label>
                <input type="password" id="password" name="password" class="form-control" required>
            </div>

            <!-- Re-Password -->
            <div class="form-group">
                <label for="repassword">Nhập lại mật khẩu</label>
                <input type="password" id="repassword" class="form-control" required>
            </div>

            <!-- Submit -->
            <div class="form-group">
                <button type="submit" class="btn btn-primary">Tạo tài khoản</button>
            </div>
        </form>

        <p>Nếu bạn đã có tài khoản? 
            <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
        </p>
    </div>
</body>
</html>
