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
public class TabelLaporan {
    
    private Connection Koneksidb;
    private String username="root";
    private String password="";
    private String dbname="perkebunan";
    private String urlKoneksi="jdbc:mysql://localhost/"+dbname;
    public String CEK_NM_LAPORAN, CEK_ID_ADMIN, CEK_ID_USER=null;
    public boolean duplikasi=false;
    
    public TabelLaporan(){
        try {
            Driver dbdriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(dbdriver);
            Koneksidb=DriverManager.getConnection(urlKoneksi,username,password);
            System.out.print("Database Terkoneksi");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.toString());
        }
    }
    
    public void simpanLaporan01(String id_laporan, String nm_laporan, String id_admin, String id_user){
        try {
            String sqlsimpan="insert into laporan (id_laporan, nm_laporan, id_admin, id_user) value"
                    + " ('"+id_laporan+"', '"+nm_laporan+"', '"+id_admin+"', '"+id_user+"')";
            String sqlcari="select*from laporan where id_laporan='"+id_laporan+"'";
            Statement cari=Koneksidb.createStatement();
            ResultSet data=cari.executeQuery(sqlcari);
            if (data.next()){
                JOptionPane.showMessageDialog(null, "id_laporan sudah terdaftar :D");
            } else {
                Statement perintah=Koneksidb.createStatement();
                perintah.execute(sqlsimpan);
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanLaporan02(String id_laporan, String nm_laporan, String id_admin, String id_user){
        try {
            String sqlsimpan="insert into laporan(id_laporan, nm_laporan, id_admin, id_user)"
                    + " value (?, ?, ?, ?)";
            String sqlcari= "select*from laporan where id_laporan=?";
            PreparedStatement cari=Koneksidb.prepareStatement(sqlcari);
            cari.setString(1, id_laporan);
            ResultSet data = cari.executeQuery();
            if (data.next()){
                JOptionPane.showMessageDialog(null, "id_laporan sudah terdaftar");
                this.duplikasi=true;
                this.CEK_NM_LAPORAN=data.getString("nm_laporan");
                this.CEK_ID_ADMIN=data.getString("id_admin");
                this.CEK_ID_USER=data.getString("id_user");
            } else {
                this.duplikasi=false;
                this.CEK_NM_LAPORAN=null;
                this.CEK_ID_ADMIN=null;
                this.CEK_ID_USER=null;
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlsimpan);
                perintah.setString(1, id_laporan);
                perintah.setString(2, nm_laporan);
                perintah.setString(3, id_admin);
                perintah.setString(4, id_user);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
        
    public void ubahLaporan(String id_laporan, String nm_laporan, String id_admin, String id_user){
        try {
            String sqlubah="update laporan set nm_laporan=?, id_admin=?, id_user=? where id_laporan=?";        
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlubah);
                perintah.setString(1, nm_laporan);
                perintah.setString(2, id_admin);
                perintah.setString(3, id_user);
                perintah.setString(4, id_laporan);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
        
    public void hapusLaporan(String id_laporan){
        try {
            String sqlhapus="delete from laporan where id_laporan=?";        
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlhapus);
                perintah.setString(1, id_laporan);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
         
    public void tampilDataLaporan(JTable komponentabel, String SQL){
        try {
            PreparedStatement perintah = Koneksidb.prepareStatement(SQL);
            ResultSet data = perintah.executeQuery();
            ResultSetMetaData meta = data.getMetaData();
            int jumlahkolom = meta.getColumnCount();
            DefaultTableModel modeltabel = new DefaultTableModel();
            modeltabel.addColumn("id_laporan");
            modeltabel.addColumn("nm_laporan");
            modeltabel.addColumn("id_admin");
            modeltabel.addColumn("id_user");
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