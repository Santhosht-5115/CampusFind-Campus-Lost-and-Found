package controller;

import java.io.IOException;
import java.util.List;

import dao.LostItemDAO;
import model.LostItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/lostItems")
public class LostItemServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        LostItemDAO dao = new LostItemDAO();

        List<LostItem> LostItems = dao.getAllLostItems();

        request.setAttribute("lostItems", LostItems);

        request.getRequestDispatcher("lost-items.jsp")
               .forward(request, response);
    }
}