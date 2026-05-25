package com.library.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import com.library.config.DBConnection;
import com.library.model.User;

public class UserRepository {

    private Connection con;

    public UserRepository() {
        con = DBConnection.getConnection();
    }

    // Register လုပ်ချိန်မှာ password ကို hash ပြောင်းပြီး role ကိုသတ်မှတ်သိမ်းမယ်
    public boolean register(User user) {
        try {
            String sql = "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            String hashPassword = BCrypt.hashpw(
                    user.getPassword(),
                    BCrypt.gensalt());

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, hashPassword);

            String role = user.getRole() == null || user.getRole().trim().isEmpty()
                    ? "USER"
                    : user.getRole().trim().toUpperCase();

            ps.setString(4, role);

            int row = ps.executeUpdate();
            return row > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Login လုပ်ချိန် email နဲ့ user ထုတ်ပြီး password hash ကိုစစ်မယ်
    public User login(String email, String password) {
        try {
            String sql = "SELECT * FROM users WHERE email=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String dbPassword = rs.getString("password");
                boolean match = BCrypt.checkpw(password, dbPassword);

                // Password မှန်မှ session ထဲသိမ်းမယ့် user object ပြန်ပေး
                if (match) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    return user;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean isAdminExists() {
        try {
            String sql = "SELECT COUNT(*) FROM users WHERE role='ADMIN'";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Default admin account ကို bootstrap လုပ်ရန် helper
    public void ensureDefaultAdmin(String name,
                                   String email,
                                   String password) {
        try {
            String checkSql = "SELECT id FROM users WHERE email=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);

            checkPs.setString(1, email);

            ResultSet rs = checkPs.executeQuery();

            String hashPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            if (rs.next()) {
                String updateSql =
                        "UPDATE users SET name=?, password=?, role='ADMIN' WHERE email=?";
                PreparedStatement updatePs = con.prepareStatement(updateSql);

                updatePs.setString(1, name);
                updatePs.setString(2, hashPassword);
                updatePs.setString(3, email);

                updatePs.executeUpdate();
            } else {
                User admin = new User();
                admin.setName(name);
                admin.setEmail(email);
                admin.setPassword(password);
                admin.setRole("ADMIN");

                register(admin);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<User> getAll() {

        List<User> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));

                list.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public void softDelete(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE users SET status='INACTIVE' WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<User> getAllActive() {

        List<User> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE status='ACTIVE'";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));

                list.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public User findById(int id) {

        User user = null;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                user.setStatus(rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
    
    //duplicate email check
    public boolean isEmailTaken(String email, int id) {

        boolean exists = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT id FROM users WHERE email=? AND id != ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setInt(2, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }
    
    public void update(User user) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE users SET name=?, email=?, role=?, status=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getRole());
            ps.setString(4, user.getStatus());
            ps.setInt(5, user.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public int countAll() {
        return getCount("SELECT COUNT(*) FROM users");
    }

    public int countActive() {
        return getCount("SELECT COUNT(*) FROM users WHERE TRIM(UPPER(status))='ACTIVE'");
    }

    private int getCount(String sql) {

        int count = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    
    public List<User> searchByEmail(String email) {

        List<User> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE email LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + email + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));

                list.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public User getById(int id) {

        User user = null;

        try {
            String sql =
                "SELECT * FROM users WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {
                user = new User();

                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
    
}
