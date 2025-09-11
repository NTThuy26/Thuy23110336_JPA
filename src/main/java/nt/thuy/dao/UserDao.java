package nt.thuy.dao;

import nt.thuy.entity.User;

public interface UserDao {
	User findById(Long id);
	void update(User user);
	
	User login(String username, String password);
}
