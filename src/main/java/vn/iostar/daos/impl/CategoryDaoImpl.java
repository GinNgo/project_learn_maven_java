package vn.iostar.daos.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import vn.iostar.configs.DBConnect;
import vn.iostar.daos.CategoryDao;
import vn.iostar.models.CategoryModel;

public class CategoryDaoImpl extends DBConnect implements CategoryDao {
	@Override
	public void insert(CategoryModel category) {
	String sql = "INSERT INTO category(cate_name,icons) VALUES (?,?)";
	try {
	Connection con = super.getConnection();
	PreparedStatement ps = con.prepareStatement(sql);
	ps.setString(1, category.getCatename());
	ps.setString(2, category.getIcon());
	ps.executeUpdate();
	} catch (Exception e) {
	e.printStackTrace();
	}
}

	@Override
	public void edit(CategoryModel category) {
	String sql = "UPDATE category SET cate_name = ?, icons=? WHERE cate_id = ?";
	try {
		Connection con = super.getConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1, category.getCatename());
		ps.setString(2, category.getIcon());
		ps.setInt(3, category.getCateid());
		ps.executeUpdate();
		} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}
	}

	@Override
	public void delete(int id) {
		String sql = "DELETE FROM category WHERE cate_id = ?";
		try {
			Connection con = super.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public CategoryModel get(int id) {
		String sql = "SELECT * FROM category WHERE cate_id = ? ";
		try {
			Connection con = super.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				CategoryModel category = new CategoryModel();
				category.setCateid(rs.getInt("cate_id"));
				category.setCatename(rs.getString("cate_name"));
				category.setIcon(rs.getString("icons"));
				return category;
			}
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public CategoryModel get(String name) {
	    String sql = "SELECT * FROM category WHERE cate_name = ? ";
	    try {
	        Connection con = super.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, name);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            CategoryModel category = new CategoryModel();
	            category.setCateid(rs.getInt("cate_id"));
	            category.setCatename(rs.getString("cate_name"));
	            category.setIcon(rs.getString("icons"));
	            return category;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	@Override
	public List<CategoryModel> search(String keyword) {
	    List<CategoryModel> list = new ArrayList<>();
	    String sql = "SELECT * FROM category WHERE cate_name LIKE ? ";
	    try {
	        Connection con = super.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, "%" + keyword + "%"); 
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            CategoryModel category = new CategoryModel();
	            category.setCateid(rs.getInt("cate_id"));
	            category.setCatename(rs.getString("cate_name"));
	            category.setIcon(rs.getString("icons"));
	            list.add(category);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}


	@Override
	public List<CategoryModel> getAll() {
		List<CategoryModel> categories = new ArrayList<CategoryModel>();
		String sql = "SELECT * FROM Category";
		try {
			Connection conn = super.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				CategoryModel category = new CategoryModel();
				category.setCateid(rs.getInt("cate_id"));
				category.setCatename(rs.getString("cate_name"));
				category.setIcon(rs.getString("icons"));
				categories.add(category);
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return categories;
	}
}