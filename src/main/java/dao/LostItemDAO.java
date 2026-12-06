package dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.LostItem;
import util.DBConnection;

public class LostItemDAO {

    public boolean addLostItem(LostItem item) {

        String sql = "INSERT INTO lost_items "
                   + "(user_id, item_name, category, brand, color, "
                   + "description, lost_location, lost_date, image_path, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, item.getUserId());
            ps.setString(2, item.getItemName());
            ps.setString(3, item.getCategory());
            ps.setString(4, item.getBrand());
            ps.setString(5, item.getColor());
            ps.setString(6, item.getDescription());
            ps.setString(7, item.getLostLocation());
            ps.setDate(8, item.getLostDate());
            ps.setString(9, item.getImagePath());
            ps.setString(10, item.getStatus());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }
    
    
    public List<LostItem> getAllLostItems() {

        List<LostItem> list = new ArrayList<>();

        String sql = "SELECT * FROM lost_items ORDER BY lost_id DESC";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                LostItem item = new LostItem();

                item.setLostId(rs.getInt("lost_id"));
                item.setUserId(rs.getInt("user_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setBrand(rs.getString("brand"));
                item.setColor(rs.getString("color"));
                item.setDescription(rs.getString("description"));
                item.setLostLocation(rs.getString("lost_location"));
                item.setLostDate(rs.getDate("lost_date"));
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
    
    public List<LostItem> getLostItemsByUser(int userId) {

        List<LostItem> list = new ArrayList<>();

        String sql = "SELECT * FROM lost_items WHERE user_id = ? ORDER BY lost_id DESC";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                LostItem item = new LostItem();

                item.setLostId(rs.getInt("lost_id"));
                item.setUserId(rs.getInt("user_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setBrand(rs.getString("brand"));
                item.setColor(rs.getString("color"));
                item.setDescription(rs.getString("description"));
                item.setLostLocation(rs.getString("lost_location"));
                item.setLostDate(rs.getDate("lost_date"));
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