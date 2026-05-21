package com.library.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.library.config.DBConnection;
import com.library.model.Category;
import com.library.model.CheatSheet;


public class CategoryRepository {

    Connection con = DBConnection.getConnection();

    // ========================
    // 1️⃣ ADD CATEGORY
    // ========================
    public boolean add(Category category) {

        try {

            String sql =
                    "INSERT INTO categories(name) VALUES(?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, category.getName());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
 // ========================
    // 2️⃣ GET ALL CATEGORY
    // ========================
    public List<Category> findAll() {

        List<Category> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM categories";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Category c = new Category();

                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    

    // ========================
    // 3️⃣ UPDATE CATEGORY
    // ========================
    public void update(Category c) {

        try {

            String sql =
                    "UPDATE categories SET name=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setInt(2, c.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ========================
    // 4️⃣ DELETE CATEGORY
    // ========================
    public boolean delete(int id) {

        try {

            String sql = "DELETE FROM categories WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ========================
    // 5️⃣ FIND BY ID
    // ========================
    public Category findById(int id) {

        Category category = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM categories WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                category = new Category();

                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return category;
    }
    
    public int countAll() {

        int count = 0;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM categories";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }

	public List<Category> getAll() {

    List<Category> list =
            new ArrayList<>();

    try {

        String sql =
                "SELECT * FROM categories";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ResultSet rs =
                ps.executeQuery();

        while (rs.next()) {

            Category c =
                    new Category();

            c.setId(
                rs.getInt("id"));

            c.setName(
                rs.getString("name"));

            list.add(c);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    
   
}