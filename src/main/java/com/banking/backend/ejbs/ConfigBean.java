package com.banking.backend.ejbs;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

@Startup
@Singleton
public class ConfigBean {

    @EJB
    private UserBean userBean;

    @PostConstruct
    public void populateDB() {
        System.out.println("Hello Java EE!");
        userBean.create();
    }

}
