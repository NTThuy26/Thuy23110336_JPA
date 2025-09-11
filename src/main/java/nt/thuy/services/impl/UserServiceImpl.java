package nt.thuy.services.impl;

import nt.thuy.dao.UserDao;
import nt.thuy.dao.impl.UserDaoImpl;
import nt.thuy.entity.User;
import nt.thuy.services.UserService;

public class UserServiceImpl implements UserService {
    private UserDao userDao = new UserDaoImpl();

    @Override
    public User findById(Long id) {
        return userDao.findById(id);
    }

    @Override
    public void update(User user) {
        userDao.update(user);
    }
    
    @Override
    public User login(String username, String password) {
        return userDao.login(username, password);
    }
}
