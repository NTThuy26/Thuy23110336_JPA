package nt.thuy.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import nt.thuy.configs.JPAConfig;
import nt.thuy.dao.CategoryDao;
import nt.thuy.entity.Category;

public class CategoryDaoImpl implements CategoryDao {

	@Override
	public List<Category> findAll() {
//		EntityManager enma = JPAConfig.getEntityManager();
//		TypedQuery<Category> query = enma.createNamedQuery("Category.findAll", Category.class);
//		String jpql = "Select c from Category c";
//		TypedQuery<Category> query = enma.createQuery(jpql, Category.class);
//		return null;
		EntityManager enma = JPAConfig.getEntityManager();
	    try {
	        TypedQuery<Category> query = enma.createNamedQuery("Category.findAll", Category.class);
	        return query.getResultList();
	    } finally {
	        enma.close();
	    }
	}

	@Override
	public void create(Category category) {
		EntityManager enma = JPAConfig.getEntityManager();
	    try {
	        enma.getTransaction().begin();
	        enma.persist(category);
	        enma.getTransaction().commit();
	    } catch (Exception e) {
	        enma.getTransaction().rollback();
	        e.printStackTrace();
	    } finally {
	        enma.close();
	    }
		
	}

	@Override
	public void update(Category category) {
		EntityManager enma = JPAConfig.getEntityManager();
	    try {
	        enma.getTransaction().begin();
	        enma.merge(category);
	        enma.getTransaction().commit();
	    } catch (Exception e) {
	        enma.getTransaction().rollback();
	        e.printStackTrace();
	    } finally {
	        enma.close();
	    }
		
	}

	@Override
	public void delete(int id) {
		EntityManager enma = JPAConfig.getEntityManager();
	    try {
	        enma.getTransaction().begin();
	        Category cate = enma.find(Category.class, id);
	        if (cate != null) {
	            enma.remove(cate);
	        }
	        enma.getTransaction().commit();
	    } catch (Exception e) {
	        enma.getTransaction().rollback();
	        e.printStackTrace();
	    } finally {
	        enma.close();
	    }
	}

	@Override
	public Category findById(int id) {
		EntityManager enma = JPAConfig.getEntityManager();
	    try {
	        return enma.find(Category.class, id);
	    } finally {
	        enma.close();
	    }
	}
	
	@Override
	public List<Category> findByUserId(int userId) {
	    EntityManager em = JPAConfig.getEntityManager();
	    try {
	        String jpql = "SELECT c FROM Category c JOIN FETCH c.user WHERE c.user.id = :uid";
	        return em.createQuery(jpql, Category.class)
	                 .setParameter("uid", userId)
	                 .getResultList();
	    } finally {
	        em.close();
	    }
	}

}
