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
public class crudproduk {
    private String database = "pbo_2310010110";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public String  var_nm ,var_hrg ,var_ktgr= null;
    public boolean validasi = false;
    
    public crudproduk(){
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
                model.addColumn("idproduk"); 
                model.addColumn("namaproduk");
                model.addColumn("hargaproduk");
                model.addColumn("kategoriproduk");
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
    
    public void simpanProSTS(String id, String nm, String hrg, String ktgr){
        try {
           String cekPrimary = "SELECT * FROM  produk WHERE idproduk='"+id+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nnamaproduk : "+data.getString("namaproduk")+
                       "\nhargaproduk :"+data.getString("hargaproduk")+
                       "\nkategoriproduk :"+data.getString("kategoriproduk");
               JOptionPane.showMessageDialog(null, "id order sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_nm = data.getString("namaproduk");
               this.var_hrg = data.getString("hargaproduk");
               this.var_ktgr = data.getString("kategoriproduk");
           }
           else{
               String sql = "INSERT INTO produk VALUES"
                   + "('"+id+"', '"+nm+"', '"+hrg+"', '"+ktgr+"')";
           
           Statement perintah = koneksiDB.createStatement();
           perintah.execute(sql);
           JOptionPane.showMessageDialog(null, "berhasil disimpan");
           
               this.validasi = false;
               this.var_nm = null;
               this.var_hrg = null;
               this.var_ktgr = null;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void simpanProPST(String id, String nm, String hrg ,String ktgr){
        try {
           String sql = "INSERT INTO produk (idproduk, namaproduk, hargaproduk, kategoriproduk) value(?, ?, ?,?)";
           String cekPrimary = "SELECT * FROM  pembayaran WHERE idorder='"+id+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nnamaproduk : "+data.getString("namaproduk")+
                       "\nhargaproduk :"+data.getString("hargaproduk")+
                       "\nkategoriproduk :"+data.getString("kategoriproduk");
               JOptionPane.showMessageDialog(null, "id produk sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_nm = data.getString("namaproduk");
               this.var_hrg = data.getString("hargaproduk");
               this.var_ktgr = data.getString("kategoriproduk");
           }
           else {
           PreparedStatement perintah = koneksiDB.prepareStatement(sql);
           perintah.setString(1, id);
           perintah.setString(2, nm);
           perintah.setString(3, hrg);
           perintah.setString(4, ktgr);
           perintah.executeUpdate();
           JOptionPane.showMessageDialog(null, "Berhasil disimpan");
           
                this.validasi = true;
                this.var_nm = nm;
                this.var_hrg = hrg;
                this.var_ktgr = ktgr;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
        
    }
    
    public void ubahProSTS(String id, String nm, String hrg ,String ktgr){
        try {
            String sqlUbah = "UPDATE produk SET namaproduk='" + nm + "', hargaproduk='" + hrg + "', kategoriproduk='" + ktgr + "'WHERE idproduk='" + id + "'";
            Statement ubah = koneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahProPST(String id, String nm, String hrg, String ktgr){
        try {
            String sqlUbah = "UPDATE produk SET namaproduk=?, hargaproduk=?, kategoriproduk=? WHERE idproduk=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nm);
            ubah.setString(2, hrg);
            ubah.setString(3, ktgr);
            ubah.setString(4, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusProSTS(String id) {
        try {
            String sqlHapus = "DELETE FROM produk WHERE idproduk='" + id + "'";
            Statement hapus = koneksiDB.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusProPST(String id) {
        try {
            String sqlHapus = "DELETE FROM produk WHERE idproduk=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, id);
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
    

