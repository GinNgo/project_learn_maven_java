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

@WebServlet(urlPatterns = { "/admin/category/edit" })
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
maxFileSize = 1024 * 1024 * 10, // 10MB
maxRequestSize = 1024 * 1024 * 50) // 50MB
public class CategoryEditController extends BaseController {
	/**
	 * 
	 */


	private static final long serialVersionUID = 1L;
	CategoryService cateService = new CategoryServiceImpl();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id = req.getParameter("id");
		CategoryModel category = cateService.get(Integer.parseInt(id));
		req.setAttribute("cate", category);
		RequestDispatcher dispatcher =
		req.getRequestDispatcher("/views/admin/category/edit-category.jsp");
		dispatcher.forward(req, resp);
	}

	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html");

        try {
            // Lấy dữ liệu form
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");

            // Lấy file upload
            Part filePart = req.getPart("icon");

            // Lấy đường dẫn thư mục upload trong project
            String uploadPath = req.getServletContext().getRealPath("/uploads/category");
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            String fileName = null;
            if (filePart != null && filePart.getSize() > 0) {
                String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                String ext = submittedFileName.substring(submittedFileName.lastIndexOf("."));
                fileName = System.currentTimeMillis() + ext;
                filePart.write(uploadPath + File.separator + fileName);
            }

            // Tạo đối tượng mới
            CategoryModel newCategory = new CategoryModel();
            newCategory.setCateid(id);
            newCategory.setCatename(name);
            if (fileName != null) {
                newCategory.setIcon("category/" + fileName);
            }
        

            // Gọi service xử lý cập nhật (bao gồm xóa ảnh cũ nếu có)
            cateService.edit(id, newCategory, uploadPath);

            resp.sendRedirect(req.getContextPath() + "/admin/category/list");

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi khi cập nhật category");
        }
    }
}
