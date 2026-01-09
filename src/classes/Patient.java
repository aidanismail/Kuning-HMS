/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ruri
 */
public class Patient {
    private int idPasien, umur;
    private String nama, tglLahir, jk, alamat, noTelp, email, riwayatPenyakit;
    
    // Constructor
    public Patient() {
        this.idPasien = 0;
        this.nama = "";
        this.umur = 0;
        this.tglLahir = "";
        this.jk = "";
        this.alamat = "";
        this.noTelp = "";
        this.email = "";
        this.riwayatPenyakit = "";
    }
    
    public Patient(int idPasien, String nama, int umur, String tglLahir, String jk, String alamat, String noTelp, String email, String riwayatPenyakit) {
        this.idPasien = idPasien;
        this.nama = nama;
        this.umur = umur;
        this.tglLahir = tglLahir;
        this.jk = jk;
        this.alamat = alamat;
        this.noTelp = noTelp;
        this.email = email;
        this.riwayatPenyakit = riwayatPenyakit;
    }

    public int getIdPasien() {
        return idPasien;
    }

    public void setIdPasien(int idPasien) {
        this.idPasien = idPasien;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTglLahir() {
        return tglLahir;
    }

    public void setTglLahir(String tglLahir) {
        this.tglLahir = tglLahir;
    }

    public String getJk() {
        return jk;
    }

    public void setJk(String jk) {
        this.jk = jk;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoTelp() {
        return noTelp;
    }

    public void setNoTelp(String noTelp) {
        this.noTelp = noTelp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRiwayatPenyakit() {
        return riwayatPenyakit;
    }

    public void setRiwayatPenyakit(String riwayatPenyakit) {
        this.riwayatPenyakit = riwayatPenyakit;
    }

    @Override
    public String toString() {
        return "Patient{" + "idPasien=" + idPasien + ", umur=" + umur + ", nama=" + nama + ", tglLahir=" + tglLahir + ", jk=" + jk + ", alamat=" + alamat + ", noTelp=" + noTelp + ", email=" + email + ", riwayatPenyakit=" + riwayatPenyakit + '}';
    }    

    void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
