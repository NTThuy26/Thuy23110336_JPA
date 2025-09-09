package nt.thuy.dao;

import nt.thuy.entity.User;

public interface UserDao {
	User findByUsername(String username);
}
