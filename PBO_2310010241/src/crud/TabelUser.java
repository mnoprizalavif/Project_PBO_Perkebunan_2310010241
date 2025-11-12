/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import java.sql.ResultSetMetaData;

/**
 *
 * @author DIMZY
 */
public class TabelUser {
    
    private Connection Koneksidb;
    private String username="root";
    private String password="";
    private String dbname="perkebunan";
    private String urlKoneksi="jdbc:mysql://localhost/"+dbname;
    public String CEK_NAMA, CEK_KABUPATEN, CEK_USERNAME, CEK_PASSWORD, CEK_NIK=null;
    public boolean duplikasi=false;
    
    public TabelUser(){
        try {
            Driver dbdriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(dbdriver);
            Koneksidb=DriverManager.getConnection(urlKoneksi,username,password);
            System.out.print("Database Terkoneksi");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.toString());
        }
    }
    
    public void simpanUser01(String id_user, String nama, String kabupaten, String username, String password, String nik){
        try {
            String sqlsimpan="insert into user (id_user, nama, kabupaten, username, password, nik) value"
                    + " ('"+id_user+"', '"+nama+"', '"+kabupaten+"', '"+username+"', '"+password+"', '"+nik+"')";
            String sqlcari="select*from user where id_user='"+id_user+"'";
            Statement cari=Koneksidb.createStatement();
            ResultSet data=cari.executeQuery(sqlcari);
            if (data.next()){
                JOptionPane.showMessageDialog(null, "id_user sudah terdaftar :D");
            } else {
                Statement perintah=Koneksidb.createStatement();
                perintah.execute(sqlsimpan);
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanUser02(String id_user, String nama, String kabupaten, String username, String password, String nik){
        try {
            String sqlsimpan="insert into user(id_user, nama, kabupaten, username, password, nik)"
                    + " value (?, ?, ?, ?, ?, ?)";
            String sqlcari= "select*from user where id_user=?";
            PreparedStatement cari=Koneksidb.prepareStatement(sqlcari);
            cari.setString(1, id_user);
            ResultSet data = cari.executeQuery();
            if (data.next()){
                JOptionPane.showMessageDialog(null, "id_user sudah terdaftar");
                this.duplikasi=true;
                this.CEK_NAMA=data.getString("nama");
                this.CEK_KABUPATEN=data.getString("kabupaten");
                this.CEK_USERNAME=data.getString("username");
                this.CEK_PASSWORD=data.getString("password");
                this.CEK_NIK=data.getString("nik");
            } else {
                this.duplikasi=false;
                this.CEK_NAMA=null;
                this.CEK_KABUPATEN=null;
                this.CEK_USERNAME=null;
                this.CEK_PASSWORD=null;
                this.CEK_NIK=null;
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlsimpan);
                perintah.setString(1, id_user);
                perintah.setString(2, nama);
                perintah.setString(3, kabupaten);
                perintah.setString(4, username);
                perintah.setString(5, password);
                perintah.setString(6, nik);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
        
    public void ubahUser(String id_user, String nama, String kabupaten, String username, String password, String nik){
        try {
            String sqlubah="update user set nama=?, kabupaten=?, username=?, password=?, nik=? where id_user=?";        
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlubah);
                perintah.setString(1, nama);
                perintah.setString(2, kabupaten);
                perintah.setString(3, username);
                perintah.setString(4, password);
                perintah.setString(5, nik);
                perintah.setString(6, id_user);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
        
    public void hapusUser(String id_user){
        try {
            String sqlhapus="delete from user where id_user=?";        
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlhapus);
                perintah.setString(1, id_user);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
         
    public void tampilDataUser(JTable komponentabel, String SQL){
        try {
            PreparedStatement perintah = Koneksidb.prepareStatement(SQL);
            ResultSet data = perintah.executeQuery();
            ResultSetMetaData meta = data.getMetaData();
            int jumlahkolom = meta.getColumnCount();
            DefaultTableModel modeltabel = new DefaultTableModel();
            modeltabel.addColumn("id_user");
            modeltabel.addColumn("nama");
            modeltabel.addColumn("kabupaten");
            modeltabel.addColumn("username");
            modeltabel.addColumn("password");
            modeltabel.addColumn("nik");
            while(data.next()){
                Object[] row = new Object[jumlahkolom];
                for(int i=1; i<=jumlahkolom; i++){
                    row[i-1]=data.getObject(i);
                }
                modeltabel.addRow(row);
            }
            komponentabel.setModel(modeltabel);
        } catch (Exception e) {
        }
    }
}