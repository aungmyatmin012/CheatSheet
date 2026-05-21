package com.library.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.library.config.DBConnection;
import com.library.model.CheatSheet;

public class FavoriteRepository {

    Connection con =
            DBConnection.getConnection();

    // already favorite?
    public boolean isFavorite(int userId,
            int cheatSheetId) {

try {

String sql =
"SELECT id FROM favorites " +
"WHERE user_id=? " +
"AND cheat_sheet_id=?";

PreparedStatement ps =
  con.prepareStatement(sql);

ps.setInt(1, userId);
ps.setInt(2, cheatSheetId);

ResultSet rs =
  ps.executeQuery();

return rs.next();

} catch (Exception e) {
e.printStackTrace();
}

return false;
}

    // add favorite
    public void add(int userId, int cheatSheetId) {

        try {

        	String sql =
        			"INSERT INTO favorites(user_id, cheat_sheet_id)" +
                "VALUES (?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, cheatSheetId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // remove favorite
    public void remove(int userId, int cheatSheetId) {

        try {

            String sql =
                "DELETE FROM favorites " +
                "WHERE user_id=? " +
                "AND cheat_sheet_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, cheatSheetId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // my favorites
    public List<CheatSheet> getMyFavorites(int userId){

        List<CheatSheet> list =
                new ArrayList<>();

        try {

            String sql =
                "SELECT cs.*, u.name AS creator " +
                "FROM favorites f " +
                "JOIN cheat_sheets cs " +
                "ON f.cheat_sheet_id = cs.id " +
                "JOIN users u " +
                "ON cs.user_id = u.id " +
                "WHERE f.user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()){

                CheatSheet cs =
                        new CheatSheet();

                cs.setId(rs.getInt("id"));
                cs.setTitle(rs.getString("title"));
                cs.setContent(rs.getString("content"));
                cs.setCategoryId(rs.getInt("category_id"));
                cs.setUserId(rs.getInt("user_id"));
                cs.setStatus(rs.getString("status"));
                cs.setCreator(rs.getString("creator"));
                cs.setViews(rs.getInt("views"));
                cs.setCreatedAt(rs.getString("created_at"));

                list.add(cs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}