package controller;

import java.io.IOException;

import dao.MatchDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/confirmMatch")
public class ConfirmMatchServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null) {

            response.sendRedirect("login.html");

            return;
        }

        User user =
                (User) session.getAttribute("user");

        if (user == null) {

            response.sendRedirect("login.html");

            return;
        }

        String matchIdString =
                request.getParameter("matchId");

        if (matchIdString == null ||
            matchIdString.trim().isEmpty()) {

            response.sendRedirect("matches");

            return;
        }

        int matchId =
                Integer.parseInt(matchIdString);

        int userId =
                user.getUserId();

        MatchDAO dao =
                new MatchDAO();

        boolean result =
                dao.updateMatchStatus(
                        matchId,
                        userId,
                        "CONFIRMED"
                );

        if (result) {

            response.sendRedirect("matches");

        } else {

            response.sendRedirect("error.html");
        }
    }
}