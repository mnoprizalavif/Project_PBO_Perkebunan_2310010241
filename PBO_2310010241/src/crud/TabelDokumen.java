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
public class TabelDokumen {
    
    private Connection Koneksidb;
    private String username="root";
    private String password="";
    private String dbname="perkebunan";
    private String urlKoneksi="jdbc:mysql://localhost/"+dbname;
    public String CEK_NAMA_DOKUMEN, CEK_PERIODE, CEK_TGL_PENGIRIMAN, CEK_NM_PENGIRIM, CEK_NIK, CEK_FILE=null;
    public boolean duplikasi=false;
    
    public TabelDokumen(){
        try {
            Driver dbdriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(dbdriver);
            Koneksidb=DriverManager.getConnection(urlKoneksi,username,password);
            System.out.print("Database Terkoneksi");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.toString());
        }
    }
    
    public void simpanDokumen01(String id_dokumen, String nama_dokumen, String periode, 
                                String tgl_pengiriman, String nm_pengirim, String nik, 
                                String file_dokumen, String id_user){
        try {
            String sqlsimpan="insert into dokumen (id_dokumen, nama_dokumen, periode, tgl_pengiriman, nm_pengirim, nik, file_dokumen, id_user) value"
                    + " ('"+id_dokumen+"', '"+nama_dokumen+"', '"+periode+"', '"+tgl_pengiriman+"', '"+nm_pengirim+"', '"+nik+"', '"+file_dokumen+"', '"+id_user+"')";
            String sqlcari="select*from dokumen where id_dokumen='"+id_dokumen+"'";
            Statement cari=Koneksidb.createStatement();
            ResultSet data=cari.executeQuery(sqlcari);
            if (data.next()){
                JOptionPane.showMessageDialog(null, "id_dokumen sudah terdaftar :D");
            } else {
                Statement perintah=Koneksidb.createStatement();
                perintah.execute(sqlsimpan);
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanDokumen02(String id_dokumen, String nama_dokumen, String periode, 
                                String tgl_pengiriman, String nm_pengirim, String nik, 
                                String file_dokumen, String id_user){
        try {
            String sqlsimpan="insert into dokumen(id_dokumen, nama_dokumen, periode, tgl_pengiriman, nm_pengirim, nik, file_dokumen, id_user)"
                    + " value (?, ?, ?, ?, ?, ?, ?, ?)";
            String sqlcari= "select*from dokumen where id_dokumen=?";
            PreparedStatement cari=Koneksidb.prepareStatement(sqlcari);
            cari.setString(1, id_dokumen);
            ResultSet data = cari.executeQuery();
            if (data.next()){
                JOptionPane.showMessageDialog(null, "id_dokumen sudah terdaftar");
                this.duplikasi=true;
                this.CEK_NAMA_DOKUMEN=data.getString("nama_dokumen");
                this.CEK_PERIODE=data.getString("periode");
                this.CEK_TGL_PENGIRIMAN=data.getString("tgl_pengiriman");
                this.CEK_NM_PENGIRIM=data.getString("nm_pengirim");
                this.CEK_NIK=data.getString("nik");
                this.CEK_FILE=data.getString("file_dokumen");
            } else {
                this.duplikasi=false;
                this.CEK_NAMA_DOKUMEN=null;
                this.CEK_PERIODE=null;
                this.CEK_TGL_PENGIRIMAN=null;
                this.CEK_NM_PENGIRIM=null;
                this.CEK_NIK=null;
                this.CEK_FILE=null;
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlsimpan);
                perintah.setString(1, id_dokumen);
                perintah.setString(2, nama_dokumen);
                perintah.setString(3, periode);
                perintah.setString(4, tgl_pengiriman);
                perintah.setString(5, nm_pengirim);
                perintah.setString(6, nik);
                perintah.setString(7, file_dokumen);
                perintah.setString(8, id_user);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
        
    public void ubahDokumen(String id_dokumen, String nama_dokumen, String periode, 
                            String tgl_pengiriman, String nm_pengirim, String nik, 
                            String file_dokumen, String id_user){
        try {
            String sqlubah="update dokumen set nama_dokumen=?, periode=?, tgl_pengiriman=?, nm_pengirim=?, nik=?, file_dokumen=?, id_user=? where id_dokumen=?";        
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlubah);
                perintah.setString(1, nama_dokumen);
                perintah.setString(2, periode);
                perintah.setString(3, tgl_pengiriman);
                perintah.setString(4, nm_pengirim);
                perintah.setString(5, nik);
                perintah.setString(6, file_dokumen);
                perintah.setString(7, id_user);
                perintah.setString(8, id_dokumen);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
        
    public void hapusDokumen(String id_dokumen){
        try {
            String sqlhapus="delete from dokumen where id_dokumen=?";        
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlhapus);
                perintah.setString(1, id_dokumen);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
         
    public void tampilDataDokumen(JTable komponentabel, String SQL){
        try {
            PreparedStatement perintah = Koneksidb.prepareStatement(SQL);
            ResultSet data = perintah.executeQuery();
            ResultSetMetaData meta = data.getMetaData();
            int jumlahkolom = meta.getColumnCount();
            DefaultTableModel modeltabel = new DefaultTableModel();
            modeltabel.addColumn("id_dokumen");
            modeltabel.addColumn("nama_dokumen");
            modeltabel.addColumn("periode");
            modeltabel.addColumn("tgl_pengiriman");
            modeltabel.addColumn("nm_pengirim");
            modeltabel.addColumn("nik");
            modeltabel.addColumn("file_dokumen");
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