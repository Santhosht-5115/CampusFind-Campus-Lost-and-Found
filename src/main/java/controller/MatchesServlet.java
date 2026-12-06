package controller;

import java.io.IOException;
import java.util.List;

import dao.MatchDAO;

import model.Match;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/matches")
public class MatchesServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {


        HttpSession session =
                request.getSession(false);


        if (session == null) {

            response.sendRedirect(
                    "login.html"
            );

            return;
        }


        User user =
                (User) session.getAttribute("user");


        if (user == null) {

            response.sendRedirect(
                    "login.html"
            );

            return;
        }


        /*
         * RUN MATCHING FIRST
         *
         * This makes sure newly added
         * lost/found items are checked.
         */
        MatchItemServlet matcher =
                new MatchItemServlet();

        matcher.createMatches();


        /*
         * GET CURRENT LOGGED-IN USER
         * MATCHES
         */

        int userId =
                user.getUserId();


        MatchDAO dao =
                new MatchDAO();


        List<Match> matches =
                dao.getMatchesByLostUser(
                        userId
                );


        request.setAttribute(
                "matches",
                matches
        );


        request.getRequestDispatcher(
                "/matches.jsp"
        ).forward(
                request,
                response
        );
    }
}