package controller;

import java.io.IOException;
import java.util.List;

import dao.LostItemDAO;
import model.LostItem;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/myLostItems")
public class MyLostItemsServlet extends HttpServlet {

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

        LostItemDAO dao = new LostItemDAO();

        List<LostItem> lostItems =
                dao.getLostItemsByUser(userId);

        request.setAttribute("lostItems", lostItems);

        request.getRequestDispatcher("/my-lost-items.jsp")
               .forward(request, response);
    }
}