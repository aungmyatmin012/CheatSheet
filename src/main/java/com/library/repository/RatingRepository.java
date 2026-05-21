package com.library.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.library.config.DBConnection;

public class RatingRepository {

    Connection con = DBConnection.getConnection();

    public void saveOrUpdate(int userId, int cheatSheetId, int rating) {

        try {
            String sql =
                "INSERT INTO ratings(user_id, cheat_sheet_id, rating_value) " +
                "VALUES(?,?,?) " +
                "ON DUPLICATE KEY UPDATE rating_value=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, cheatSheetId);
            ps.setInt(3, rating);
            ps.setInt(4, rating);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double getAverageRating(int cheatSheetId) {

        try {

            String sql =
                "SELECT AVG(rating_value) AS avg_rating " +
                "FROM ratings " +
                "WHERE cheat_sheet_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, cheatSheetId);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                return rs.getDouble("avg_rating");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int getRatingCount(int cheatSheetId) {

        try {
            String sql =
                "SELECT COUNT(*) AS total " +
                "FROM ratings WHERE cheat_sheet_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cheatSheetId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}