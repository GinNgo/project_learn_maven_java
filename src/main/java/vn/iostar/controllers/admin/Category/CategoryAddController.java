package vn.iostar.controllers.admin.Category;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import vn.iostar.controllers.BaseController;
import vn.iostar.models.CategoryModel;
import vn.iostar.services.CategoryService;
import vn.iostar.services.impl.CategoryServiceImpl;

@WebServlet(urlPatterns = { "/admin/category/add" })
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
maxFileSize = 1024 * 1024 * 10, // 10MB
maxRequestSize = 1024 * 1024 * 50) // 50MB
public class CategoryAddController extends BaseController {
		/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	CategoryService cateService = new CategoryServiceImpl();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher dispatcher =
		req.getRequestDispatcher("/views/admin/category/add-category.jsp");
		dispatcher.forward(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html");

        try {
            // Lấy dữ liệu từ form
            String name = req.getParameter("name");

            // Xử lý file upload
            Part filePart = req.getPart("icon");
            String fileName = null;
            if (filePart != null && filePart.getSize() > 0) {
                String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                String ext = submittedFileName.substring(submittedFileName.lastIndexOf("."));
                fileName = System.currentTimeMillis() + ext;

                // Đường dẫn lưu file
                String uploadPath = req.getServletContext().getRealPath("/uploads/category");
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }

                // Ghi file vào thư mục uploads/category
                filePart.write(uploadPath + File.separator + fileName);
            }

            // Tạo CategoryModel
            CategoryModel category = new CategoryModel();
            category.setCatename(name);
            if (fileName != null) {
                category.setIcon("category/" + fileName); // lưu relative path
            }

            // Gọi service insert
            cateService.insert(category);

            // Redirect về list
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Có lỗi xảy ra khi thêm category");
        }
    }
	
}
