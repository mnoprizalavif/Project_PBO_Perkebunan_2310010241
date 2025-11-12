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
public class TabelAdmin {
    
    private Connection Koneksidb;
    private String username="root";
    private String password="";
    private String dbname="perkebunan";
    private String urlKoneksi="jdbc:mysql://localhost/"+dbname;
    public String CEK_NAMA, CEK_USERNAME, CEK_PASSWORD=null;
    public boolean duplikasi=false;
    
    public TabelAdmin(){
        try {
            Driver dbdriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(dbdriver);
            Koneksidb=DriverManager.getConnection(urlKoneksi,username,password);
            System.out.print("Database Terkoneksi");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.toString());
        }
    }
    
    public void simpanadmin01(String id_admin, String nm_admin, String user, String pass){
        try {
            String sqlsimpan="insert into admin (id_admin, nm_admin, user, pass) value"
                    + " ('"+id_admin+"', '"+nm_admin+"', '"+user+"', '"+pass+"')";
            String sqlcari="select*from admin where id_admin='"+id_admin+"'";
            Statement cari=Koneksidb.createStatement();
            ResultSet data=cari.executeQuery(sqlcari);
            if (data.next()){
                JOptionPane.showMessageDialog(null, "id_admin sudah terdaftar :D");
            } else {
                Statement perintah=Koneksidb.createStatement();
                perintah.execute(sqlsimpan);
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
     public void simpanadmin02(String id_admin, String nm_admin, String user, String pass){
        try {
            String sqlsimpan="insert into admin(id_admin, nm_admin, user, pass)"
                    + " value (?, ?, ?, ?)";
            String sqlcari= "select*from admin where id_admin=?";
            PreparedStatement cari=Koneksidb.prepareStatement(sqlcari);
            cari.setString(1, id_admin);
            ResultSet data = cari.executeQuery();
            if (data.next()){
                JOptionPane.showMessageDialog(null, "id_admin sudah terdaftar");
                this.duplikasi=true;
                this.CEK_NAMA=data.getString("nm_admin");
                this.CEK_USERNAME=data.getString("user");
                this.CEK_PASSWORD=data.getString("pass");
            } else {
                this.duplikasi=false;
                this.CEK_NAMA=null;
                this.CEK_USERNAME=null;
                this.CEK_PASSWORD=null;
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlsimpan);
                perintah.setString(1, id_admin );
                perintah.setString(2, nm_admin);
                perintah.setString(3, user);
                perintah.setString(4, pass);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
     }
        
        public void ubahAdmin(String id_admin, String nm_admin, String user, String pass){
        try {
            String sqlubah="update admin set nm_admin=?, user=?, pass=? where id_admin=?";        
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlubah);
                perintah.setString(1, nm_admin );
                perintah.setString(2, user);
                perintah.setString(3, pass);
                perintah.setString(4, id_admin);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
        
         public void hapusAdmin(String id_admin){
        try {
            String sqlhapus="delete from admin where id_admin=?";        
                PreparedStatement perintah=Koneksidb.prepareStatement(sqlhapus);
                perintah.setString(1, id_admin);
                perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
         
    public void tampilDataAdmin(JTable komponentabel, String SQL){
        try {
            PreparedStatement perintah = Koneksidb.prepareStatement(SQL);
            ResultSet data = perintah.executeQuery();
            ResultSetMetaData meta = data.getMetaData();
            int jumlahkolom = meta.getColumnCount();
            DefaultTableModel modeltabel = new DefaultTableModel();
            modeltabel.addColumn("id_admin");
            modeltabel.addColumn("nm_admin");
            modeltabel.addColumn("user");
            modeltabel.addColumn("pass");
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
