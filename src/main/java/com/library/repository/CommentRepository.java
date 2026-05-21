package com.library.repository;

import java.sql.*;
import java.util.*;

import com.library.config.DBConnection;
import com.library.model.Comment;

public class CommentRepository {

    Connection con = DBConnection.getConnection();

    public boolean add(Comment comment) {

        try {
            String sql =
                "INSERT INTO comments(content, user_id, cheatsheet_id) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, comment.getContent());
            ps.setInt(2, comment.getUserId());
            ps.setInt(3, comment.getCheatSheetId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Comment> getByCheatSheet(int cheatSheetId) {

        List<Comment> list = new ArrayList<>();

        try {
            String sql =
                "SELECT cm.*, u.name AS user_name " +
                "FROM comments cm " +
                "JOIN users u ON cm.user_id = u.id " +
                "WHERE cm.cheatsheet_id=? " +
                "ORDER BY cm.id DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cheatSheetId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Comment c = new Comment();

                c.setId(rs.getInt("id"));
                c.setContent(rs.getString("content"));
                c.setUserId(rs.getInt("user_id"));
                c.setCheatSheetId(rs.getInt("cheatsheet_id"));
                c.setUserName(rs.getString("user_name"));
                c.setCreatedAt(rs.getString("created_at"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public Comment getByIdAndUser(int id, int userId) {

        Comment c = null;

        try {
            String sql =
                "SELECT * FROM comments WHERE id=? AND user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                c = new Comment();

                c.setId(rs.getInt("id"));
                c.setContent(rs.getString("content"));
                c.setUserId(rs.getInt("user_id"));
                c.setCheatSheetId(rs.getInt("cheatsheet_id"));
                c.setCreatedAt(rs.getString("created_at"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return c;
    }
    
    public boolean updateByUser(Comment c) {

        try {
            String sql =
                "UPDATE comments SET content=? WHERE id=? AND user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getContent());
            ps.setInt(2, c.getId());
            ps.setInt(3, c.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public boolean deleteByUser(int id, int userId) {

        try {
            String sql =
                "DELETE FROM comments WHERE id=? AND user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}