///* 13
// * To change this license header, choose License Headers in Project Properties.
// * To change this template file, choose Tools | Templates
// * and open the template in the editor.
// */
//package model;
//
///**
// *
// * @author Win-Main
// */
//public class User {
//    private final int idUser;
//    private final String username;
//    private final String role;
//    private final boolean aktif;
//
//    public User(int idUser, String username, String role, boolean aktif) {
//        this.idUser = idUser;
//        this.username = username;
//        this.role = role;
//        this.aktif = aktif;
//    }
//
//    public int getIdUser() { return idUser; }
//    public String getUsername() { return username; }
//    public String getRole() { return role; }
//    public boolean isAktif() { return aktif; }
//    public boolean isAdmin() { return "ADMIN".equalsIgnoreCase(role); }
//}

package model;

public class User {
    private int idUser;
    private String username;
    private String email;
    private String noHp;
    private String fotoProfil;
    private String passwordHash;
    private String role;
    private boolean aktif;
    private String namaLengkap;

    // Konstruktor Kosong
    public User() {}

    // Konstruktor Lengkap (Sesuai Skema Database)
    public User(int idUser, String username, String email, String noHp, String fotoProfil, String passwordHash, String role, boolean aktif) {
        this.idUser = idUser;
        this.username = username;
        this.email = email;
        this.noHp = noHp;
        this.fotoProfil = fotoProfil;
        this.passwordHash = passwordHash;
        this.role = role;
        this.aktif = aktif;
    }

    // Getter dan Setter
    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }

    public String getFotoProfil() { return fotoProfil; }
    public void setFotoProfil(String fotoProfil) { this.fotoProfil = fotoProfil; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isAktif() { return aktif; }
    public void setAktif(boolean aktif) { this.aktif = aktif; }

    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }

    public boolean isAdmin() { return "ADMIN".equalsIgnoreCase(role); }
}
