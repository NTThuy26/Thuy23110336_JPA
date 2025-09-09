package nt.thuy.services.impl;

import java.util.List;

import nt.thuy.dao.CategoryDao;
import nt.thuy.dao.impl.CategoryDaoImpl;
import nt.thuy.entity.Category;
import nt.thuy.services.CategoryService;

public class CategoryServiceImpl implements CategoryService{

	CategoryDao cateDao = new CategoryDaoImpl();
	
	@Override
	public List<Category> findAll() {

		return cateDao.findAll();
	}

	@Override
	public void create(Category category) {
		cateDao.create(category);
	}

	@Override
	public void update(Category category) {
		cateDao.update(category);
	}

	@Override
	public void delete(int id) {
		cateDao.delete(id);
	}

	@Override
	public Category findById(int id) {
		return cateDao.findById(id);
	}
	
	@Override
	public List<Category> findByUserId(int id) {
	    return cateDao.findByUserId(id);
	}

}
