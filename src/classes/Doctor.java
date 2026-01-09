/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ruri
 */
public class Doctor {
    private int idDokter;
    private String nama, spesialis, noTelp, email;

    // Constructor
    public Doctor() {
        this.idDokter = 0;
        this.nama = "";
        this.spesialis = "";
        this.noTelp = "";
        this.email = "";
    }
    
    public Doctor(int idDokter, String nama, String spesialis, String noTelp, String email) {
        this.idDokter = idDokter;
        this.nama = nama;
        this.spesialis = spesialis;
        this.noTelp = noTelp;
        this.email = email;
    }

    public int getIdDokter() {
        return idDokter;
    }

    public void setIdDokter(int idDokter) {
        this.idDokter = idDokter;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getSpesialis() {
        return spesialis;
    }

    public void setSpesialis(String spesialis) {
        this.spesialis = spesialis;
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

    @Override
    public String toString() {
        return "Doctor{" + "idDokter=" + idDokter + ", nama=" + nama + ", spesialis=" + spesialis + ", noTelp=" + noTelp + ", email=" + email + '}';
    }
    
}
