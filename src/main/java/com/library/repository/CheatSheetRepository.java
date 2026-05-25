package com.library.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.library.config.DBConnection;
import com.library.model.Category;
import com.library.model.CheatSheet;

public class CheatSheetRepository {

    Connection con = DBConnection.getConnection();

    // ADD CHEATSHEET
    public boolean add(CheatSheet cheatSheet) {

        try {

            String sql =
                    "INSERT INTO cheat_sheets(title, content, category_id) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, cheatSheet.getTitle());
            ps.setString(2, cheatSheet.getContent());
            ps.setInt(3, cheatSheet.getCategoryId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public List<Category> getAllCategories() {

        List<Category> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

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
    
    public List<CheatSheet> getAll() {

        List<CheatSheet> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM cheat_sheets";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CheatSheet c = new CheatSheet();

                c.setId(rs.getInt("id"));
                c.setTitle(rs.getString("title"));
                c.setContent(rs.getString("content"));
                c.setCategoryId(rs.getInt("category_id"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public int countAll() {

        int count = 0;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM cheat_sheets";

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
    
    public void delete(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "DELETE FROM cheat_sheets WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public CheatSheet findById(int id) {

        CheatSheet c = null;

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM cheat_sheets WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                c = new CheatSheet();

                c.setId(rs.getInt("id"));
                c.setTitle(rs.getString("title"));
                c.setContent(rs.getString("content"));
                c.setCategoryId(rs.getInt("category_id"));

                // ADD
                c.setCreatedAt(
                        rs.getString("created_at"));

                c.setUpdatedAt(
                        rs.getString("updated_at"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return c;
    }
    
    public boolean update(CheatSheet cs) {

        try {

            String sql =
                    "UPDATE cheat_sheets " +
                    "SET title=?, " +
                    "content=?, " +
                    "category_id=?, " +
                    "updated_at=NOW() " +
                    "WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, cs.getTitle());
            ps.setString(2, cs.getContent());
            ps.setInt(3, cs.getCategoryId());
            ps.setInt(4, cs.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public List<CheatSheet> getByCategory(int categoryId) {

        List<CheatSheet> list =
                new ArrayList<>();

        String sql =
            "SELECT * FROM cheat_sheets WHERE category_id=?";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, categoryId);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                CheatSheet c =
                        new CheatSheet();

                c.setId(rs.getInt("id"));

                c.setTitle(
                        rs.getString("title"));

                c.setContent(
                        rs.getString("content"));

                c.setCategoryId(
                        rs.getInt("category_id"));

                list.add(c);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

	
	
	public List<CheatSheet> getPublishedByCategory(int categoryId) {

	    List<CheatSheet> list = new ArrayList<>();

	    try {

	        String sql =
	            "SELECT cs.*, u.name AS creator " +
	            "FROM cheat_sheets cs " +
	            "JOIN users u ON cs.user_id = u.id " +
	            "WHERE cs.category_id=? AND cs.status='published'";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, categoryId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            CheatSheet cs = new CheatSheet();

	            cs.setId(rs.getInt("id"));
	            cs.setTitle(rs.getString("title"));
	            cs.setContent(rs.getString("content"));

	            cs.setCategoryId(rs.getInt("category_id"));
	            cs.setUserId(rs.getInt("user_id"));

	            // 🔥 creator name (JOIN result)
	            cs.setCreator(rs.getString("creator"));

	            cs.setStatus(rs.getString("status"));
	            //cs.setCreatedAt(rs.getString("created_at"));
	            //cs.setUpdatedAt(rs.getString("updated_at"));

	            list.add(cs);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public boolean insert(CheatSheet cs) {

	    try {

	        String sql =
	        "INSERT INTO cheat_sheets(title, content, category_id, user_id, status) VALUES(?,?,?,?,?)";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setString(1, cs.getTitle());
	        ps.setString(2, cs.getContent());
	        ps.setInt(3, cs.getCategoryId());
	        ps.setInt(4, cs.getUserId());
	        ps.setString(5, cs.getStatus());

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}

	public List<CheatSheet> getAllPublished() {

    List<CheatSheet> list =
            new ArrayList<>();

    try {

        String sql =
        "SELECT cs.*, u.name AS creator " +
        "FROM cheat_sheets cs " +
        "JOIN users u ON cs.user_id=u.id " +
        "WHERE cs.status='published'";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()) {

            CheatSheet cs =
                    new CheatSheet();

            cs.setId(rs.getInt("id"));
            cs.setTitle(rs.getString("title"));
            cs.setContent(rs.getString("content"));
            cs.setCreator(rs.getString("creator"));
            
            

            list.add(cs);
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return list;
}

	public List<CheatSheet> getByUser(int userId) {

	    List<CheatSheet> list =
	            new ArrayList<>();

	    try {

	        String sql =
	        "SELECT * FROM cheat_sheets WHERE user_id=?";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setInt(1, userId);

	        ResultSet rs =
	                ps.executeQuery();

	        while(rs.next()) {

	            CheatSheet cs =
	                    new CheatSheet();

	            cs.setId(rs.getInt("id"));
	            cs.setTitle(rs.getString("title"));
	            cs.setContent(rs.getString("content"));
	            cs.setStatus(rs.getString("status"));

	            cs.setRejectedReason(
	                    rs.getString("rejected_reason"));

	            // ADD THIS 👇
	            cs.setReviewedAt(
	                    rs.getString("reviewed_at"));

	            cs.setCreatedAt(
	                    rs.getString("created_at"));

	            list.add(cs);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public CheatSheet getDetailById(int id) {

	    CheatSheet cs = null;

	    try {

	    	String sql =
	    		    "SELECT cs.*, " +
	    		    "c.name AS category_name, " +
	    		    "u.name AS creator, " +
	    		    "COUNT(cm.id) AS comment_count " +
	    		    "FROM cheat_sheets cs " +
	    		    "JOIN categories c ON cs.category_id = c.id " +
	    		    "JOIN users u ON cs.user_id = u.id " +
	    		    "LEFT JOIN comments cm ON cs.id = cm.cheatsheet_id " +
	    		    "WHERE cs.id = ? " +
	    		    "GROUP BY cs.id, c.name, u.name";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            cs = new CheatSheet();

	            cs.setId(rs.getInt("id"));
	            cs.setTitle(rs.getString("title"));
	            cs.setContent(rs.getString("content"));
	            cs.setCategoryId(rs.getInt("category_id"));
	            cs.setUserId(rs.getInt("user_id"));
	            cs.setStatus(rs.getString("status"));

	            cs.setCategoryName(rs.getString("category_name"));
	            cs.setCreator(rs.getString("creator"));
	            cs.setCreatedAt(rs.getString("created_at"));
	            cs.setViews(rs.getInt("views"));
	            cs.setCommentCount(rs.getInt("comment_count"));
	            cs.setUserId(
	                    rs.getInt("user_id"));
	            

	            
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return cs;
	}

	public CheatSheet getByIdAndUser(int id, int userId) {

	    CheatSheet cs = null;

	    try {
	        String sql =
	            "SELECT * FROM cheat_sheets WHERE id=? AND user_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);
	        ps.setInt(2, userId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            cs = new CheatSheet();

	            cs.setId(rs.getInt("id"));
	            cs.setTitle(rs.getString("title"));
	            cs.setContent(rs.getString("content"));
	            cs.setCategoryId(rs.getInt("category_id"));
	            cs.setUserId(rs.getInt("user_id"));
	            cs.setStatus(rs.getString("status"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return cs;
	}

	public boolean updateByUser(CheatSheet cs) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql =
	                "UPDATE cheat_sheets " +
	                "SET title=?, " +
	                "content=?, " +
	                "category_id=?, " +
	                "status=?, " +
	                "updated_at=NOW() " +
	                "WHERE id=? AND user_id=?";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setString(1, cs.getTitle());
	        ps.setString(2, cs.getContent());
	        ps.setInt(3, cs.getCategoryId());
	        ps.setString(4, cs.getStatus());
	        ps.setInt(5, cs.getId());
	        ps.setInt(6, cs.getUserId());

	        int row = ps.executeUpdate();

	        System.out.println("UPDATED ROW = " + row);

	        return row > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}

	public boolean deleteByUser(int id, int userId) {

	    try {
	        String sql =
	            "DELETE FROM cheat_sheets WHERE id=? AND user_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, id);
	        ps.setInt(2, userId);

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}

	public List<CheatSheet> searchPublished(String keyword) {

    List<CheatSheet> list =
            new ArrayList<>();

    try {

        String sql =
            "SELECT cs.*, u.name AS creator, c.name AS category_name " +
            "FROM cheat_sheets cs " +
            "JOIN users u ON cs.user_id = u.id " +
            "JOIN categories c ON cs.category_id = c.id " +
            "WHERE cs.status = 'published' " +
            "AND (cs.title LIKE ? OR cs.content LIKE ? OR c.name LIKE ?) " +
            "ORDER BY cs.id DESC";

        PreparedStatement ps =
                con.prepareStatement(sql);

        String search =
                "%" + keyword + "%";

        ps.setString(1, search);
        ps.setString(2, search);
        ps.setString(3, search);

        ResultSet rs =
                ps.executeQuery();

        while (rs.next()) {

            CheatSheet cs =
                    new CheatSheet();

            cs.setId(rs.getInt("id"));
            cs.setTitle(rs.getString("title"));
            cs.setContent(rs.getString("content"));
            cs.setCategoryId(rs.getInt("category_id"));
            cs.setUserId(rs.getInt("user_id"));
            cs.setStatus(rs.getString("status"));

            cs.setCreator(rs.getString("creator"));
            cs.setCategoryName(rs.getString("category_name"));

            list.add(cs);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
	
	public void increaseView(int id) {

	    try {
	        String sql =
	            "UPDATE cheat_sheets SET views = views + 1 WHERE id=?";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setInt(1, id);
	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public List<CheatSheet> getPendingCheatSheets() {

	    List<CheatSheet> list =
	            new ArrayList<>();

	    try {

	        String sql =
	            "SELECT cs.*, u.name AS creator, c.name AS category_name " +
	            "FROM cheat_sheets cs " +
	            "JOIN users u ON cs.user_id=u.id " +
	            "JOIN categories c ON cs.category_id=c.id " +
	            "WHERE cs.status='pending' " +
	            "ORDER BY cs.id DESC";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ResultSet rs =
	                ps.executeQuery();

	        while(rs.next()) {

	            CheatSheet cs =
	                    new CheatSheet();

	            cs.setId(rs.getInt("id"));
	            cs.setTitle(rs.getString("title"));
	            cs.setContent(rs.getString("content"));

	            cs.setCreator(rs.getString("creator"));
	            cs.setCategoryName(
	                    rs.getString("category_name"));

	            list.add(cs);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}

	public boolean approveCheatSheet(int id) {

    try {

        String sql =
            "UPDATE cheat_sheets " +
            "SET status='published' " +
            "WHERE id=?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, id);

        return ps.executeUpdate() > 0;

    } catch(Exception e) {
        e.printStackTrace();
    }

    return false;
}
	
	public List<CheatSheet> getPublishedByUser(int userId) {

	    List<CheatSheet> list =
	            new ArrayList<>();

	    try {
	        String sql =
	            "SELECT cs.*, c.name AS category_name, " +
	            "COUNT(cm.id) AS comment_count " +
	            "FROM cheat_sheets cs " +
	            "JOIN categories c ON cs.category_id = c.id " +
	            "LEFT JOIN comments cm ON cs.id = cm.cheatsheet_id " +
	            "WHERE cs.user_id=? " +
	            "AND cs.status='published' " +
	            "GROUP BY cs.id, c.name " +
	            "ORDER BY cs.id DESC";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setInt(1, userId);

	        ResultSet rs =
	                ps.executeQuery();

	        while (rs.next()) {
	            CheatSheet cs =
	                    new CheatSheet();

	            cs.setId(rs.getInt("id"));
	            cs.setTitle(rs.getString("title"));
	            cs.setContent(rs.getString("content"));
	            cs.setUserId(rs.getInt("user_id"));
	            cs.setCategoryId(rs.getInt("category_id"));
	            cs.setStatus(rs.getString("status"));
	            cs.setCategoryName(rs.getString("category_name"));
	            cs.setViews(rs.getInt("views"));
	            cs.setCommentCount(rs.getInt("comment_count"));
	            cs.setCreatedAt(rs.getString("created_at"));

	            list.add(cs);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public boolean alreadyViewed(int cheatSheetId,
            int userId) {

try {

String sql =
"SELECT * FROM cheatsheet_views " +
"WHERE cheatsheet_id=? " +
"AND user_id=?";

PreparedStatement ps =
con.prepareStatement(sql);

ps.setInt(1, cheatSheetId);
ps.setInt(2, userId);

ResultSet rs =
ps.executeQuery();

return rs.next();

} catch (Exception e) {
e.printStackTrace();
}

return false;
}
	
	public void saveView(int cheatSheetId,
            int userId) {

try {

String sql =
   "INSERT INTO cheatsheet_views" +
   "(cheatsheet_id,user_id) " +
   "VALUES(?,?)";

PreparedStatement ps =
       con.prepareStatement(sql);

ps.setInt(1, cheatSheetId);
ps.setInt(2, userId);

ps.executeUpdate();

} catch (Exception e) {
e.printStackTrace();
}
}
	
	public List<String> getViewUsers(int cheatSheetId){

	    List<String> list =
	            new ArrayList<>();

	    try {

	        String sql =
	            "SELECT u.name " +

	            "FROM cheatsheet_views cv " +

	            "JOIN users u " +
	            "ON cv.user_id = u.id " +

	            "WHERE cv.cheatsheet_id=?";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setInt(1, cheatSheetId);

	        ResultSet rs =
	                ps.executeQuery();

	        while(rs.next()){

	            list.add(
	                rs.getString("name"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public boolean reject(int id, String reason) {

	    try {

	        String sql =
	            "UPDATE cheat_sheets " +
	            "SET status='rejected', rejected_reason=? " +
	            "WHERE id=?";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setString(1, reason);
	        ps.setInt(2, id);

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	public boolean approve(int id) {

	    try {

	        String sql =
	            "UPDATE cheat_sheets " +
	            "SET status='published', " +
	            "reviewed_at=NOW() " +
	            "WHERE id=?";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setInt(1, id);

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	public boolean addByUser(CheatSheet cs) {

	    try {

	        String sql =
	            "INSERT INTO cheat_sheets(" +
	            "title, " +
	            "content, " +
	            "category_id, " +
	            "visibility, " +
	            "status, " +
	            "user_id" +
	            ") VALUES(?,?,?,?,?,?)";

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setString(1, cs.getTitle());
	        ps.setString(2, cs.getContent());
	        ps.setInt(3, cs.getCategoryId());
	        ps.setString(4, cs.getVisibility());
	        ps.setString(5, cs.getStatus());
	        ps.setInt(6, cs.getUserId());

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
}
