////package dao;
////
////import config.Database;
////import java.sql.Connection;
////import java.sql.PreparedStatement;
////import java.sql.ResultSet;
////import java.sql.SQLException;
////import model.User;
////import util.PasswordUtil;
////
////public class UserDAO {
////    public User authenticate(String username, char[] password) throws SQLException {
////        String sql = "SELECT id_user, username, password_hash, role, aktif FROM users WHERE username=? AND aktif=1";
////        try (Connection conn = Database.getConnection();
////             PreparedStatement ps = conn.prepareStatement(sql)) {
////            ps.setString(1, username);
////            try (ResultSet rs = ps.executeQuery()) {
////                if (rs.next() && PasswordUtil.verify(password, rs.getString("password_hash"))) {
////                    return new User(
////                        rs.getInt("id_user"),
////                        rs.getString("username"),
////                        rs.getString("role"),
////                        rs.getBoolean("aktif")
////                    );
////                }
////            }
////        }
////        return null;
////    }
////}
//
//package dao;
//
//import config.Database;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import model.User;
//import util.PasswordUtil;
//
//public class UserDAO {
//
//    /**
//     * Otentikasi login user (Method Asli SIKURSUS)
//     */
//    public User authenticate(String username, char[] password) throws SQLException {
//        String sql = "SELECT id_user, username, email, no_hp, foto_profil, password_hash, role, aktif FROM users WHERE username=? AND aktif=1";
//        try (Connection conn = Database.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setString(1, username);
//            try (ResultSet rs = ps.executeQuery()) {
//                if (rs.next() && PasswordUtil.verify(password, rs.getString("password_hash"))) {
//                    return new User(
//                        rs.getInt("id_user"),
//                        rs.getString("username"),
//                        rs.getString("email"),
//                        rs.getString("no_hp"),
//                        rs.getString("foto_profil"),
//                        rs.getString("password_hash"),
//                        rs.getString("role"),
//                        rs.getBoolean("aktif")
//                    );
//                }
//            }
//        }
//        return null;
//    }
//
//    /**
//     * Memperbarui data profil pengguna
//     */
//    public boolean updateProfile(User user) {
//        String sql = "UPDATE users SET email = ?, no_hp = ?, foto_profil = ? WHERE id_user = ?";
//        try (Connection conn = Database.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            
//            ps.setString(1, user.getEmail());
//            ps.setString(2, user.getNoHp());
//            ps.setString(3, user.getFotoProfil());
//            ps.setInt(4, user.getIdUser());
//            
//            return ps.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    /**
//     * Memperbarui password user yang sudah di-hash
//     */
//    public boolean updatePassword(int idUser, String newPasswordHash) {
//        String sql = "UPDATE users SET password_hash = ? WHERE id_user = ?";
//        try (Connection conn = Database.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            
//            ps.setString(1, newPasswordHash);
//            ps.setInt(2, idUser);
//            
//            return ps.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}

package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
import util.PasswordUtil;

public class UserDAO {

    /**
     * Otentikasi login user (Mode Bypass Hash & Plain Text)
     */
    public User authenticate(String username, char[] password) throws SQLException {
        String inputPassword = new String(password);
        String sql = "SELECT id_user, username, email, no_hp, foto_profil, password_hash, role, aktif FROM users WHERE username=? AND (aktif=1 OR status='AKTIF')";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, username);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String dbPassword = rs.getString("password_hash");
                    
                    // 1. Cek pencocokan Plain Text langsung
                    boolean isValid = inputPassword.equals(dbPassword);
                    
                    // 2. Jika plain text gagal, coba lewat PasswordUtil tanpa bikin crash
                    if (!isValid) {
                        try {
                            isValid = PasswordUtil.verify(password, dbPassword);
                        } catch (Exception e) {
                            isValid = false;
                        }
                    }

                    // Jika validasi berhasil
                    if (isValid) {
                        return new User(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("email"),
                            rs.getString("no_hp"),
                            rs.getString("foto_profil"),
                            rs.getString("password_hash"),
                            rs.getString("role"),
                            rs.getBoolean("aktif")
                        );
                    }
                }
            }
        }
        return null;
    }

    /**
     * Memperbarui data profil pengguna
     */
    public boolean updateProfile(User user) {
        String sql = "UPDATE users SET email = ?, no_hp = ?, foto_profil = ? WHERE id_user = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, user.getEmail());
            ps.setString(2, user.getNoHp());
            ps.setString(3, user.getFotoProfil());
            ps.setInt(4, user.getIdUser());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Memperbarui password user
     */
    public boolean updatePassword(int idUser, String newPasswordHash) {
        String sql = "UPDATE users SET password_hash = ? WHERE id_user = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, newPasswordHash);
            ps.setInt(2, idUser);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}