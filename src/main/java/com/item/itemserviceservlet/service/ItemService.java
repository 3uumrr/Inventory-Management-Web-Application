package com.item.itemserviceservlet.service;

import com.item.itemserviceservlet.model.Item;

import java.util.List;

public interface ItemService {
    Item getItem(Long id);
    List<Item> getItems();
    boolean createItem(Item item);
    boolean deleteItem(Long id);
    boolean updateItem(Item item);
}
