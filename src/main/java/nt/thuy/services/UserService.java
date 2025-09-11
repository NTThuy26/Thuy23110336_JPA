package nt.thuy.services;

import nt.thuy.entity.User;

public interface UserService {
	User findById(Long id);
    void update(User user);
    
    User login(String username, String password);
}
