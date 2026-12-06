package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.FoundItem;
import model.Match;
import util.DBConnection;

public class FoundItemDAO {

    // ADD FOUND ITEM + CREATE MATCHES
    public boolean addFoundItem(FoundItem item) {

        String sql = "INSERT INTO found_items "
                + "(user_id, item_name, category, brand, color, "
                + "description, found_location, found_date, image_path, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    sql,
                    java.sql.Statement.RETURN_GENERATED_KEYS
            );

            ps.setInt(1, item.getUserId());
            ps.setString(2, item.getItemName());
            ps.setString(3, item.getCategory());
            ps.setString(4, item.getBrand());
            ps.setString(5, item.getColor());
            ps.setString(6, item.getDescription());
            ps.setString(7, item.getFoundLocation());
            ps.setDate(8, item.getFoundDate());
            ps.setString(9, item.getImagePath());
            ps.setString(10, item.getStatus());

            int result = ps.executeUpdate();

            if (result == 0) {
                con.close();
                return false;
            }

            ResultSet keys = ps.getGeneratedKeys();

            if (keys.next()) {

                int foundId = keys.getInt(1);

                String matchSql =
                        "SELECT lost_id, item_name, category, brand, color "
                        + "FROM lost_items "
                        + "WHERE status = 'ACTIVE' "
                        + "AND user_id <> ?";

                PreparedStatement matchPs =
                        con.prepareStatement(matchSql);

                matchPs.setInt(1, item.getUserId());

                ResultSet rs = matchPs.executeQuery();

                while (rs.next()) {

                    int score = 0;

                    String lostName = rs.getString("item_name");
                    String lostCategory = rs.getString("category");
                    String lostBrand = rs.getString("brand");
                    String lostColor = rs.getString("color");

                    // Item name
                    if (lostName != null &&
                        item.getItemName() != null) {

                        String l = lostName.toLowerCase();
                        String f = item.getItemName().toLowerCase();

                        if (l.equals(f) ||
                            l.contains(f) ||
                            f.contains(l)) {

                            score += 30;
                        }
                    }

                    // Category
                    if (same(lostCategory, item.getCategory())) {
                        score += 25;
                    }

                    // Brand
                    if (same(lostBrand, item.getBrand())) {
                        score += 25;
                    }

                    // Color
                    if (same(lostColor, item.getColor())) {
                        score += 20;
                    }

                    // Insert match
                    if (score >= 60) {

                        Match match = new Match();

                        match.setLostId(
                                rs.getInt("lost_id")
                        );

                        match.setFoundId(foundId);

                        match.setMatchScore(score);

                        match.setMatchStatus("PENDING");

                        new MatchDAO().addMatch(match);
                    }
                }

                rs.close();
                matchPs.close();
            }

            keys.close();
            ps.close();
            con.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // COMPARE TEXT
    private boolean same(String a, String b) {

        if (a == null || b == null) {
            return false;
        }

        return a.trim().equalsIgnoreCase(b.trim());
    }


    // GET ALL FOUND ITEMS
    public List<FoundItem> getAllFoundItems() {

        List<FoundItem> list = new ArrayList<>();

        String sql =
                "SELECT * FROM found_items "
                + "ORDER BY found_id DESC";

        try {

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                FoundItem item = new FoundItem();

                item.setFoundId(rs.getInt("found_id"));
                item.setUserId(rs.getInt("user_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setBrand(rs.getString("brand"));
                item.setColor(rs.getString("color"));
                item.setDescription(rs.getString("description"));
                item.setFoundLocation(rs.getString("found_location"));
                item.setFoundDate(rs.getDate("found_date"));
                item.setImagePath(rs.getString("image_path"));
                item.setStatus(rs.getString("status"));

                list.add(item);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }


    // GET FOUND ITEMS BY USER
    public List<FoundItem> getFoundItemsByUser(int userId) {

        List<FoundItem> list = new ArrayList<>();

        String sql =
                "SELECT * FROM found_items "
                + "WHERE user_id = ? "
                + "ORDER BY found_id DESC";

        try {

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                FoundItem item = new FoundItem();

                item.setFoundId(rs.getInt("found_id"));
                item.setUserId(rs.getInt("user_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setBrand(rs.getString("brand"));
                item.setColor(rs.getString("color"));
                item.setDescription(rs.getString("description"));
                item.setFoundLocation(rs.getString("found_location"));
                item.setFoundDate(rs.getDate("found_date"));
                item.setImagePath(rs.getString("image_path"));
                item.setStatus(rs.getString("status"));

                list.add(item);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}