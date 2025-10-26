package com.item.itemserviceservlet.service;

import com.item.itemserviceservlet.model.Item;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemServiceImpl implements ItemService {
    DataSource dataSource;
    public ItemServiceImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }


    @Override
    public Item getItem(Long id) {
        try(Connection conn = dataSource.getConnection()) {
            String query = "SELECT * FROM item WHERE id = " + id;
            ResultSet resultSet = conn.createStatement().executeQuery(query);
            if (resultSet.next()) {
                String itemName = resultSet.getString("name");
                double itemPrice = resultSet.getDouble("price");
                int itemQuantity = resultSet.getInt("total_number");
                return new Item(id, itemName, itemPrice, itemQuantity);
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Item> getItems() {
        try(Connection conn = dataSource.getConnection()) {
            String query = "SELECT * FROM item ORDER BY id";
            ResultSet resultSet = conn.createStatement().executeQuery(query);
            List<Item> items = new ArrayList<>();
            while (resultSet.next()) {
                Long id = resultSet.getLong("id");
                String itemName = resultSet.getString("name");
                double itemPrice = resultSet.getDouble("price");
                int itemQuantity = resultSet.getInt("total_number");

                items.add(new Item(id, itemName, itemPrice, itemQuantity));
            }

            return items;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean createItem(Item item) {
        try(Connection conn = dataSource.getConnection()) {
            String query = "INSERT INTO item (name, price, total_number) VALUES (" + "'"+item.getName()+"'"+"," + item.getPrice()+"," +item.getTotal_number()+")";
            return conn.createStatement().executeUpdate(query) > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteItem(Long id) {
        try(Connection conn = dataSource.getConnection()) {
            String query = "DELETE FROM item WHERE id = " + id;
          return conn.createStatement().executeUpdate(query) > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean updateItem(Item item) {
        try(Connection conn = dataSource.getConnection()) {
            String query = "Update item set name = " + "'"+item.getName()+"'" + ", price = " + item.getPrice() + ", total_number = " + item.getTotal_number() + "where id = " + item.getId();
            return conn.createStatement().executeUpdate(query) > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
