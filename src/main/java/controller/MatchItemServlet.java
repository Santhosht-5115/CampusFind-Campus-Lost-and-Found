package controller;

import java.io.IOException;
import java.util.List;

import dao.LostItemDAO;
import dao.FoundItemDAO;
import dao.MatchDAO;

import model.LostItem;
import model.FoundItem;
import model.Match;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/matchItems")
public class MatchItemServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		createMatches();

		response.sendRedirect("matches");
	}

	public void createMatches() {

		LostItemDAO lostDAO = new LostItemDAO();

		FoundItemDAO foundDAO = new FoundItemDAO();

		MatchDAO matchDAO = new MatchDAO();

		List<LostItem> lostItems = lostDAO.getAllLostItems();

		List<FoundItem> foundItems = foundDAO.getAllFoundItems();

		for (LostItem lost : lostItems) {

			// Only ACTIVE lost items
			if (!"ACTIVE".equalsIgnoreCase(lost.getStatus())) {

				continue;
			}

			for (FoundItem found : foundItems) {

				// Only AVAILABLE found items
				if (!"AVAILABLE".equalsIgnoreCase(found.getStatus())) {

					continue;
				}

				double score = calculateScore(lost, found);

				if (score >= 70) {

					Match match = new Match();

					match.setLostId(lost.getLostId());

					match.setFoundId(found.getFoundId());

					match.setMatchScore(score);

					match.setMatchStatus("PENDING");

					boolean result = matchDAO.addMatch(match);

					System.out.println("Trying match: Lost ID = " + lost.getLostId() + ", Found ID = "
							+ found.getFoundId() + ", Score = " + score + ", Inserted = " + result);
				}
			}
		}
	}
	
	private boolean sameText(String value1, String value2) {

		if (value1 == null || value2 == null) {

			return false;
		}

		value1 = value1.trim().toLowerCase();

		value2 = value2.trim().toLowerCase();

		if (value1.isEmpty() || value2.isEmpty()) {

			return false;
		}

		return value1.contains(value2) || value2.contains(value1);
	}

	private double calculateScore(LostItem lost, FoundItem found) {

		double score = 0;

		if (sameText(lost.getItemName(), found.getItemName())) {

			score += 40;
		}

		if (sameText(lost.getCategory(), found.getCategory())) {

			score += 20;
		}

		if (sameText(lost.getBrand(), found.getBrand())) {

			score += 15;
		}

		if (sameText(lost.getColor(), found.getColor())) {

			score += 10;
		}

		if (sameText(lost.getLostLocation(), found.getFoundLocation())) {

			score += 15;
		}

		return score;
	}


}