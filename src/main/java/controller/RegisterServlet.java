package controller;

import java.io.IOException;

import dao.UserDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        // Get values from register.html
        int userId = Integer.parseInt(
                request.getParameter("user_id"));

        String name = request.getParameter("name");

        String email = request.getParameter("email");

        String password = request.getParameter("password");

        String phone = request.getParameter("phone");


        // Create User object
        User user = new User();

        user.setUserId(userId);
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);


        // Call DAO
        UserDAO dao = new UserDAO();

        boolean result = dao.addUser(user);


        // Check result
        if (result) {

            response.sendRedirect("login.html");

        } else {

            response.getWriter().println(
                "Registration failed. Please try again."
            );

        }
    }
}