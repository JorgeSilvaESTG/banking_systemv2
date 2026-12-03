package com.banking.backend.ejbs;

import com.banking.backend.entity.User;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class UserBean {

    @PersistenceContext
    private EntityManager entityManager;
    public void create() {
        User user = new User("jorgesilvaei03@gmail.com", "password", "Jorge", "Silva");
        entityManager.persist(user);
    }

}
