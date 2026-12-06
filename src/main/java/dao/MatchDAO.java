package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Match;
import util.DBConnection;

public class MatchDAO {

    // =========================================================
    // ADD MATCH
    // =========================================================

    public boolean addMatch(Match match) {

        String sql =
                "INSERT INTO matches " +
                "(lost_id, found_id, match_score, match_status) " +
                "VALUES (?, ?, ?, ?)";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, match.getLostId());
            ps.setInt(2, match.getFoundId());
            ps.setDouble(3, match.getMatchScore());
            ps.setString(4, match.getMatchStatus());

            int result =
                    ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // GET MATCHES FOR LOGGED-IN LOST USER
    // =========================================================

    public List<Match> getMatchesByLostUser(int userId) {

        List<Match> list =
                new ArrayList<>();

        String sql =
                "SELECT " +

                "m.match_id, " +
                "m.lost_id, " +
                "m.found_id, " +
                "m.match_score, " +
                "m.match_status, " +

                "l.item_name AS lost_item_name, " +
                "l.status AS lost_item_status, " +
                "l.image_path AS lost_image_path, " +

                "f.item_name AS found_item_name, " +
                "f.status AS found_item_status, " +
                "f.image_path AS found_image_path, " +

                "u.name AS found_user_name, " +
                "u.email AS found_user_email, " +
                "u.phone AS found_user_phone " +

                "FROM matches m " +

                "JOIN lost_items l " +
                "ON m.lost_id = l.lost_id " +

                "JOIN found_items f " +
                "ON m.found_id = f.found_id " +

                "JOIN users u " +
                "ON f.user_id = u.user_id " +

                "WHERE l.user_id = ? " +

                "ORDER BY m.match_score DESC";


        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();


            while (rs.next()) {

                Match match =
                        new Match();


                // MATCH DETAILS

                match.setMatchId(
                        rs.getInt("match_id")
                );

                match.setLostId(
                        rs.getInt("lost_id")
                );

                match.setFoundId(
                        rs.getInt("found_id")
                );

                match.setMatchScore(
                        rs.getDouble("match_score")
                );

                match.setMatchStatus(
                        rs.getString("match_status")
                );


                // LOST ITEM

                match.setLostItemName(
                        rs.getString("lost_item_name")
                );

                match.setLostItemStatus(
                        rs.getString("lost_item_status")
                );

                match.setLostImagePath(
                        rs.getString("lost_image_path")
                );


                // FOUND ITEM

                match.setFoundItemName(
                        rs.getString("found_item_name")
                );

                match.setFoundItemStatus(
                        rs.getString("found_item_status")
                );

                match.setFoundImagePath(
                        rs.getString("found_image_path")
                );


                // FOUND USER

                match.setFoundUserName(
                        rs.getString("found_user_name")
                );

                match.setFoundUserEmail(
                        rs.getString("found_user_email")
                );

                match.setFoundUserPhone(
                        rs.getString("found_user_phone")
                );


                list.add(match);
            }


            rs.close();
            ps.close();
            con.close();


        } catch (Exception e) {

            e.printStackTrace();
        }


        return list;
    }


    // =========================================================
    // CONFIRM OR REJECT MATCH
    // =========================================================

    public boolean updateMatchStatus(
            int matchId,
            int userId,
            String status) {


        String sql =
                "UPDATE matches m " +
                "JOIN lost_items l " +
                "ON m.lost_id = l.lost_id " +

                "SET m.match_status = ? " +

                "WHERE m.match_id = ? " +
                "AND l.user_id = ?";


        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);


            ps.setString(1, status);

            ps.setInt(2, matchId);

            ps.setInt(3, userId);


            int result =
                    ps.executeUpdate();


            ps.close();
            con.close();


            return result > 0;


        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // CLAIM MATCH
    // =========================================================

    public boolean claimMatch(
            int matchId,
            int userId) {


        Connection con = null;


        try {

            con =
                    DBConnection.getConnection();

            con.setAutoCommit(false);


            // GET MATCH DETAILS

            String selectSql =
                    "SELECT m.lost_id, m.found_id " +
                    "FROM matches m " +

                    "JOIN lost_items l " +
                    "ON m.lost_id = l.lost_id " +

                    "WHERE m.match_id = ? " +
                    "AND l.user_id = ? " +
                    "AND m.match_status = 'CONFIRMED'";


            PreparedStatement selectPs =
                    con.prepareStatement(selectSql);


            selectPs.setInt(1, matchId);

            selectPs.setInt(2, userId);


            ResultSet rs =
                    selectPs.executeQuery();


            if (!rs.next()) {

                rs.close();

                selectPs.close();

                con.rollback();

                return false;
            }


            int lostId =
                    rs.getInt("lost_id");

            int foundId =
                    rs.getInt("found_id");


            rs.close();

            selectPs.close();


            // UPDATE LOST ITEM

            String lostSql =
                    "UPDATE lost_items " +
                    "SET status = 'CLAIMED' " +

                    "WHERE lost_id = ? " +
                    "AND user_id = ?";


            PreparedStatement lostPs =
                    con.prepareStatement(lostSql);


            lostPs.setInt(1, lostId);

            lostPs.setInt(2, userId);


            int lostResult =
                    lostPs.executeUpdate();


            lostPs.close();


            // UPDATE FOUND ITEM

            String foundSql =
                    "UPDATE found_items " +
                    "SET status = 'CLAIMED' " +

                    "WHERE found_id = ?";


            PreparedStatement foundPs =
                    con.prepareStatement(foundSql);


            foundPs.setInt(1, foundId);


            int foundResult =
                    foundPs.executeUpdate();


            foundPs.close();


            // BOTH MUST UPDATE

            if (lostResult > 0 &&
                foundResult > 0) {

                con.commit();

                return true;

            } else {

                con.rollback();

                return false;
            }


        } catch (Exception e) {

            e.printStackTrace();


            try {

                if (con != null) {

                    con.rollback();
                }

            } catch (Exception rollbackError) {

                rollbackError.printStackTrace();
            }


            return false;


        } finally {

            try {

                if (con != null) {

                    con.setAutoCommit(true);

                    con.close();
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }
}