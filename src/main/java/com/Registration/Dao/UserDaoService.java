package com.Registration.Dao;

import com.Registration.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


@Repository
@Transactional
public class UserDaoService implements UserDao{

    @Autowired
    private HibernateTemplate hibernateTemplate;

    @Override
    public void Adduser(User user) {

        hibernateTemplate.save(user);
        hibernateTemplate.flush();
        System.out.println("DAO hit hua");

    }

}
