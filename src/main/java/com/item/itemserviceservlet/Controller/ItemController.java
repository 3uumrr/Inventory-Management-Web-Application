package com.item.itemserviceservlet.Controller;

import com.item.itemserviceservlet.dbConnection.DbDataSource;
import com.item.itemserviceservlet.model.Item;
import com.item.itemserviceservlet.service.ItemService;
import com.item.itemserviceservlet.service.ItemServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;


@WebServlet("/ItemController")
public class ItemController extends HttpServlet {

    DataSource dataSource = DbDataSource.getDataSource();
    ItemService itemService = new ItemServiceImpl(dataSource);

    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(true);
//        Cookie[] cookies = request.getCookies();
//        String cookie = "";
//        for (Cookie c : cookies) {
//            if (c.getName().equals("isLogin")) {
//                cookie =  c.getValue();
//            }
//        }
        Boolean isLogin = (Boolean) session.getAttribute("isUserLogin");
        if(isLogin != null && isLogin){
            String action = request.getParameter("action");
            if (action == null) {
                action = "getItems";
            }
            switch (action) {
                case "getItem":
                    getItem(request,response);
                    break;
                case "getItems":
                    getItems(request,response);
                    break;
                case "addItem":
                    addItemForm(request,response);
                    break;
                case "updateItem":
                    updateItemForm(request,response);
                    break;
                case "deleteItem":
                    deleteItem(request,response);
                    break;

                default:
                    getItems(request,response);
            }
        } else {
            try {
                response.sendRedirect(request.getContextPath() + "/UserController?action=login");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
            String action = request.getParameter("action");
            switch (action){
                case "add":
                    addItem(request,response);
                    break;
                case "update":
                    updateItem(request,response);
                    break;
            }
    }

    private void updateItem(HttpServletRequest request, HttpServletResponse response) {
        Long id = Long.parseLong(request.getParameter("id"));
        String itemName = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        int total_number = Integer.parseInt(request.getParameter("total_number"));
        itemService.updateItem(new Item(id,itemName, price, total_number));

        try {
            response.sendRedirect(request.getContextPath()+"/ItemController?action=getItems");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void addItem(HttpServletRequest request, HttpServletResponse response) {
        String itemName = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        int total_number = Integer.parseInt(request.getParameter("total_number"));
        Item item = new Item(itemName, price, total_number);
        itemService.createItem(item);
        try {
            response.sendRedirect(request.getContextPath() + "/ItemController?action=getItems");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private void getItems(HttpServletRequest request, HttpServletResponse response){
        List<Item> items = itemService.getItems();
        request.setAttribute("items", items);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/show-items.jsp");
        try {
            dispatcher.forward(request,response);
        } catch (ServletException | IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void getItem(HttpServletRequest request, HttpServletResponse response){
        Long id = Long.parseLong(request.getParameter("id"));
        Item item = itemService.getItem(id);
        request.setAttribute("item", item);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/show-item.jsp");
        try {
            dispatcher.forward(request, response);
        } catch (ServletException | IOException e) {
            throw new RuntimeException(e);
        }

    }


    private void addItemForm(HttpServletRequest request, HttpServletResponse response)  {
        RequestDispatcher dispatcher =  request.getRequestDispatcher("/WEB-INF/views/add-item.html");
        try {
            dispatcher.forward(request,response);
        } catch (ServletException | IOException e) {
            throw new RuntimeException(e);
        }

    }


    private void updateItemForm(HttpServletRequest request, HttpServletResponse response) {
        Long id = Long.parseLong(request.getParameter("id"));
        Item item = itemService.getItem(id);
        request.setAttribute("item", item);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/update-item.jsp");
        try {
            dispatcher.forward(request,response);
        } catch (ServletException | IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void deleteItem(HttpServletRequest request, HttpServletResponse response){
        Long id = Long.parseLong(request.getParameter("id"));
        itemService.deleteItem(id);
        try {
            response.sendRedirect(request.getContextPath() + "/ItemController?action=getItems");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }




}