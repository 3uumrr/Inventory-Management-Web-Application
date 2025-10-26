package com.item.itemserviceservlet.Controller;

import com.item.itemserviceservlet.dbConnection.DbDataSource;
import com.item.itemserviceservlet.model.User;
import com.item.itemserviceservlet.service.UserService;
import com.item.itemserviceservlet.service.UserServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/UserController")
public class UserController extends HttpServlet {
    private DataSource dataSource = DbDataSource.getDataSource();
    private UserService userService = new UserServiceImpl(dataSource);

    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        String action = request.getParameter("action");
        HttpSession session = request.getSession(false);
        Boolean isUserLogin = (Boolean) session.getAttribute("isUserLogin");
        if (isUserLogin != null && isUserLogin && !action.equals("logout")) {
            try {
                response.sendRedirect(request.getContextPath() + "/ItemController");
                return;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (action == null) {
            action = "login";
        }
        switch (action) {
            case "login":
                loginPage(request,response);
                break;
            case "signup":
                signupPage(request,response);
                break;
            case "logout":
                logout(request,response);
                break;
        }


    }

    private void logout(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        session.removeAttribute("isUserLogin");
        try {
            response.sendRedirect(request.getContextPath()+"/UserController?action=login");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void signupPage(HttpServletRequest request, HttpServletResponse response) {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/signup.html");
        try {
            dispatcher.forward(request,response);
        } catch (ServletException | IOException e) {
            throw new RuntimeException(e);
        }
    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        String action = request.getParameter("action");
        switch (action) {
            case "login":
                loginUser(request,response);
                break;
            case "signup":
                createUser(request,response);
                break;
        }

    }

    private void loginUser(HttpServletRequest request, HttpServletResponse response) {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        User user = new User(username, password);
        if(userService.userExistsInDb(user)){
//            Cookie cookie = new Cookie("isLogin", "valid");
//            cookie.setMaxAge(10);
//            response.addCookie(cookie);
            HttpSession session = request.getSession(true);
            session.setAttribute("isUserLogin", true);
            try {
                response.sendRedirect(request.getContextPath() + "/ItemController");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };
    }

    private void createUser(HttpServletRequest request, HttpServletResponse response) {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        User user = new User(username, password);
        userService.create(user);
        try {
            response.sendRedirect(request.getContextPath() + "/UserController?action=login");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void loginPage(HttpServletRequest request, HttpServletResponse response) {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/login.html");
        try {
            dispatcher.forward(request,response);
        } catch (ServletException | IOException e) {
            throw new RuntimeException(e);
        }
    }

}
