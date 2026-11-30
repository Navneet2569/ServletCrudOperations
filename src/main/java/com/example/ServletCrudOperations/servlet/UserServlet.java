package com.example.ServletCrudOperations.servlet;

import java.io.IOException;
import java.util.List;

import com.example.ServletCrudOperations.model.User;
import com.example.ServletCrudOperations.service.UserService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (id == null || name == null || email == null || mobile == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Missing required fields\"}");
        }

        User user = new User(id, name, email, mobile);

        User createdUser = userService.createUser(user);

        response.setStatus(201);
        response.setContentType("application/json");
        response.getWriter().write("{\"message\": \"User created successfully\"}");

    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");

        if (idParam == null) {
            List<User> users = userService.getAllUsers();
            response.setStatus(200);
            response.setContentType("application/json");
            response.getWriter().write(usersToJson(users));
            return;
        }
        Integer id = Integer.parseInt(idParam);

        User user = userService.getUserById(id);

        if (user == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"User not found\"}");
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(userToJson(user));

    }

    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Missing required fields\"}");
            return;
        }
        Integer id = Integer.parseInt(idParam);
        User user = userService.getUserById(id);
        if (user == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"User not found\"}");
            return;
        }
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        if (name == null || email == null || mobile == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Missing required fields\"}");
            return;
        }
        user.setName(name);
        user.setEmail(email);
        user.setMobile(mobile);
        User updatedUser = userService.updateUser(user);

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(userToJson(updatedUser));
    }

    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Missing required fields\"}");
            return;
        }
        Integer id = Integer.parseInt(idParam);
        User user = userService.getUserById(id);
        if (user == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"User not found\"}");
            return;
        }
        userService.deleteUser(id);
        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write("{\"message\": \"User deleted successfully\"}");
    }

    private String userToJson(User user) {
        return "{\"id\":" + user.getId() +
                ",\"name\":\"" + user.getName() +
                "\",\"email\":\"" + user.getEmail() +
                "\",\"mobile\":\"" + user.getMobile() + "\"}";
    }

    private String usersToJson(List<User> users) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        for (User user : users) {
            stringBuilder.append(userToJson(user));
            stringBuilder.append(",");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
