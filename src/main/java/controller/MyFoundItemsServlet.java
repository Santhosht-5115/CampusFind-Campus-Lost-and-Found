package controller;

import java.io.IOException;
import java.util.List;

import dao.FoundItemDAO;
import model.FoundItem;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/myFoundItems")
public class MyFoundItemsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect("login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.html");
            return;
        }

        int userId = user.getUserId();

        FoundItemDAO dao = new FoundItemDAO();

        List<FoundItem> foundItems =
                dao.getFoundItemsByUser(userId);

        request.setAttribute("foundItems", foundItems);

        request.getRequestDispatcher("/my-found-items.jsp")
               .forward(request, response);
    }
}