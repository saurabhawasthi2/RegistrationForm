package com.Registration.Service;

import com.Registration.Dao.UserDao;
import com.Registration.Dao.UserDaoService;
import com.Registration.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserDao dao;


    public void Adduser(User user){
        this.dao.Adduser(user);
        System.out.println("Service hit hua");
    }
}