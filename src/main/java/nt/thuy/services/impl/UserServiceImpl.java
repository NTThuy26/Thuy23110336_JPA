package nt.thuy.services.impl;

import nt.thuy.dao.UserDao;
import nt.thuy.dao.impl.UserDaoImpl;
import nt.thuy.entity.User;
import nt.thuy.services.UserService;

public class UserServiceImpl implements UserService{
	UserDao userDao = new UserDaoImpl();

    @Override
    public User login(String username, String password) {
        User u = userDao.findByUsername(username);
        if (u != null && u.getPassword().equals(password)) {
            return u;
        }
        return null;
    }
}
