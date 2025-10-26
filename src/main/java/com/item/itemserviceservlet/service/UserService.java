package com.item.itemserviceservlet.service;

import com.item.itemserviceservlet.model.User;

public interface UserService {
    void create(User user);
    boolean userExistsInDb(User user);
    boolean usernameExist(User user);

}
