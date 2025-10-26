package com.item.itemserviceservlet.service;

import com.item.itemserviceservlet.model.User;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserServiceImpl implements UserService {

    private DataSource dataSource;
    public UserServiceImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void create(User user) {
        try(Connection conn = dataSource.getConnection()) {
            if(usernameExist(user)){
                throw  new RuntimeException("User Exist");
            }
            String query = "Insert into users (username, password) values ('" + user.getUsername() + "','" + user.getPassword() + "')";
            conn.createStatement().executeQuery(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean userExistsInDb(User user) {
        try(Connection conn = dataSource.getConnection()) {
            String query = "SELECT * FROM users WHERE username = '" + user.getUsername() + "'";
            ResultSet resultSet = conn.createStatement().executeQuery(query);
            if(resultSet.next()) {
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                if (username != null && password.equals(user.getPassword())) {
                    return true;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return false;
    }

    @Override
    public boolean usernameExist(User user) {
        try(Connection conn = dataSource.getConnection()) {
            String query = "SELECT * FROM users WHERE username = '" + user.getUsername() + "'";
            ResultSet resultSet = conn.createStatement().executeQuery(query);
            if(resultSet.next()) {
                String username = resultSet.getString("username");
                if (username != null) {
                    return true;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return false;
    }
}
