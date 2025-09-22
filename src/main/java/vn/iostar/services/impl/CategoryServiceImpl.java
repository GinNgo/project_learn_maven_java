package vn.iostar.services.impl;

import java.io.File;
import java.util.List;
import vn.iostar.daos.CategoryDao;
import vn.iostar.daos.impl.CategoryDaoImpl;
import vn.iostar.models.CategoryModel;
import vn.iostar.services.CategoryService;
public class CategoryServiceImpl implements CategoryService {
	CategoryDao categoryDao = new CategoryDaoImpl();
	
	@Override
	public void insert(CategoryModel category) {
		categoryDao.insert(category);
		
	}
	@Override
	public void edit(int id, CategoryModel newCategory , String uploadPath) {
		CategoryModel oldCategory = categoryDao.get(id);
		oldCategory.setCatename(newCategory.getCatename());
		if (newCategory.getIcon() != null) {
            // Xóa ảnh cũ
            String fileName = oldCategory.getIcon();
            File file = new File(uploadPath, fileName);
            if (file.exists()) {
                file.delete();
            }

            // Cập nhật icon mới
            oldCategory.setIcon(newCategory.getIcon());
        }

		categoryDao.edit(oldCategory);
	}
	@Override
	public void delete(int id) {
		categoryDao.delete(id);
		
	}
	@Override
	public CategoryModel get(int id) {
		return categoryDao.get(id);
	}
	@Override
	public CategoryModel get(String name) {
		return categoryDao.get(name);
	}
	@Override
	public List<CategoryModel> getAll() {
		return categoryDao.getAll();
	}
	@Override
	public List<CategoryModel> search(String keyword) {
		return categoryDao.search(keyword);
	}
}
