package vn.iostar.services;

import java.util.List;

import vn.iostar.models.CategoryModel;


public interface CategoryService {
	void insert(CategoryModel category);
	void edit(int id, CategoryModel newCategory , String uploadPath);
	void delete(int id);
	CategoryModel get(int id);
	CategoryModel get(String name);
	List<CategoryModel> getAll();
	List<CategoryModel> search(String keyword);
}