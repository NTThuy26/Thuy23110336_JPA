package nt.thuy.services;

import nt.thuy.entity.User;

public interface UserService {
	User login(String username, String password);
}
