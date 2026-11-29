package com.example.ServletCrudOperations.servlet;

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
    public void doPost(HttpServletRequest request, HttpServletResponse response) {
        Integer id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (id == null || name == null || email == null || mobile == null) {
            // return 404
        }

        User user = new User(id, name, email, mobile);

        User createdUser = userService.createUser(user);

        // return json user

    }

    @Override
    public void doGet(HttpServletRequest httpServletRequest, HttpServletResponse hhtServletResponse) {
    }

    @Override
    public void doPut(HttpServletRequest httpServletRequest, HttpServletResponse hhtServletResponse) {
    }

    @Override
    public void doDelete(HttpServletRequest httpServletRequest, HttpServletResponse hhtServletResponse) {
    }
}
