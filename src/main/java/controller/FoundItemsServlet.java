package controller;

import java.io.IOException;
import java.util.List;

import dao.FoundItemDAO;
import model.FoundItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/foundItems")
public class FoundItemsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        FoundItemDAO dao = new FoundItemDAO();

        List<FoundItem> foundItems = dao.getAllFoundItems();

        request.setAttribute("foundItems", foundItems);

        request.getRequestDispatcher("found-items.jsp")
               .forward(request, response);
    }
}