/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package penjualanpupukk;

//import java.sql.DriverManager;
//import java.sql.Driver;
//import java.sql.Connection;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.sql.PreparedStatement;
//import javax.swing.JOptionPane;
//import java.sql.ResultSet;*/
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JRDesignViewer;
import net.sf.jasperreports.view.JasperViewer;
/**
 *
 * @author ridqi
 */
public class crudpembayaran {
    private String database = "pbo_2310010110";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public String  var_nm ,var_id = null;
    public boolean validasi = false;
    
    public crudpembayaran(){
         try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Berhasil koneksi");
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, " Terjadi error:\n"+e.getMessage());
        }
    }
    
    public void loadData(JTable tabel, String sql){
        try {
                Statement perintah=koneksiDB.createStatement();
                ResultSet ds=perintah.executeQuery(sql);
                ResultSetMetaData data = ds.getMetaData();
                int kolom = data.getColumnCount();
                DefaultTableModel model=new DefaultTableModel();
                
//                for(int i = 1; i < kolom; i++){
//                    model.addColumn(data.getColumnName(i));
//                }
                model.addColumn("idorder"); 
                model.addColumn("namabank");
                model.addColumn("idbanj");
                model.getDataVector().clear();
                model.fireTableDataChanged();
                while (ds.next()){
                    Object[] baris = new Object[kolom];
                    for(int j = 1; j<= kolom; j++){
                        baris[j-1] = ds.getObject(j);
                    
                    }
                    model.addRow(baris);
                    tabel.setModel(model);
                }
            } catch (SQLException e) {
            }
    }
    
    public void simpanPemSTS(String ordr, String nm, String id){
        try {
           String cekPrimary = "SELECT * FROM  pembayaran WHERE idorder='"+ordr+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nnamabank : "+data.getString("namabank")+
                       "\nidbank :"+data.getString("idbank");
               JOptionPane.showMessageDialog(null, "ID Anggota sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_nm = data.getString("namabank");
               this.var_id = data.getString("idbank");
           }
           else{
               String sql = "INSERT INTO pembayaran VALUES"
                   + "('"+ordr+"', '"+nm+"', '"+id+"')";
           
           Statement perintah = koneksiDB.createStatement();
           perintah.execute(sql);
           JOptionPane.showMessageDialog(null, "berhasil disimpan");
           
               this.validasi = false;
               this.var_nm = null;
               this.var_id = null;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void simpanPemPST(String ordr, String nm, String id){
        try {
           String sql = "INSERT INTO pembayaran (idorder, namabank, idbank) value(?, ?, ?)";
           String cekPrimary = "SELECT * FROM  pembayaran WHERE idorder='"+ordr+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nnamabank : "+data.getString("namabank")+
                       "\nidbank :"+data.getString("idbank");
               JOptionPane.showMessageDialog(null, "ID Anggota sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_nm = data.getString("namabank");
               this.var_id = data.getString("idbank");
           }
           else {
           PreparedStatement perintah = koneksiDB.prepareStatement(sql);
           perintah.setString(1, ordr);
           perintah.setString(2, nm);
           perintah.setString(3, id);
           perintah.executeUpdate();
           JOptionPane.showMessageDialog(null, "Berhasil disimpan");
           
                this.validasi = true;
                this.var_nm = nm;
                this.var_id = id;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
        
    }
    
    public void ubahPemSTS(String ordr, String nm, String id){
        try {
            String sqlUbah = "UPDATE pembayaran SET namabank='" + nm + "', idbank='" + id + "'WHERE idorder='" + ordr + "'";
            Statement ubah = koneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahPemPST(String ordr, String nm, String id){
        try {
            String sqlUbah = "UPDATE pembayaran SET namabank=?, idbank=? WHERE idorder=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nm);
            ubah.setString(2, id);
            ubah.setString(3, ordr);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusPemSTS(String ordr) {
        try {
            String sqlHapus = "DELETE FROM pembayaran WHERE idorder='" + ordr + "'";
            Statement hapus = koneksiDB.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusPemPST(String ordr) {
        try {
            String sqlHapus = "DELETE FROM pembayaran WHERE idorder=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, ordr);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
     public void cetaklaporan(String filelaporan, String SQL) {
        try {
        File laporan = new File(filelaporan);
        JasperDesign designlaporan = JRXmlLoader.load(laporan);
        JRDesignQuery querylaporan = new JRDesignQuery();
        querylaporan.setText(SQL);
        designlaporan.setQuery(querylaporan);
        JasperReport objeklaporan = JasperCompileManager.compileReport(designlaporan);
        JasperPrint objJasperPrint = JasperFillManager.fillReport(
                objeklaporan, null, this.koneksiDB);
        JasperViewer.viewReport(objJasperPrint, false);
    } catch (Exception e) {
        e.printStackTrace();
        }
     }
}
    

