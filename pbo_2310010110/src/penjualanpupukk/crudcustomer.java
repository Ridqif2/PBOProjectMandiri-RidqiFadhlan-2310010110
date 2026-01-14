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
public class crudcustomer {
    private String database = "pbo_2310010110";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public String var_alamat, var_email, var_telp = null;
    public boolean validasi = false;
    
    public crudcustomer(){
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
                model.addColumn("username"); 
                model.addColumn("alamat");
                model.addColumn("email");
                model.addColumn("Telp");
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
    
    public void simpanCustSTS(String usr, String almt, String eml, String telp){
        try {
           String cekPrimary = "SELECT * FROM  customer WHERE username='"+usr+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nalamat : "+data.getString("alamat")+
                       "\nemail :"+data.getString("email")+
                       "\ntelp :"+data.getString("telp");
               JOptionPane.showMessageDialog(null, "ID Anggota sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_alamat = data.getString("alamat");
               this.var_email = data.getString("email");
               this.var_telp = data.getString("telp");
           }
           else{
               String sql = "INSERT INTO customer VALUES"
                   + "('"+usr+"', '"+almt+"', '"+eml+"', '"+telp+"')";
           
           Statement perintah = koneksiDB.createStatement();
           perintah.execute(sql);
           JOptionPane.showMessageDialog(null, "berhasil disimpan");
           
               this.validasi = false;
               this.var_alamat = null;
               this.var_email = null;
               this.var_telp = null;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void simpanCustPST(String usr, String almt, String eml, String telp){
        try {
           String sql = "INSERT INTO customer (username, alamat, email, telp) value(?, ?, ?, ?)";
           String cekPrimary = "SELECT * FROM  customer WHERE username='"+usr+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nalamat : "+data.getString("alamat")+
                       "\nemail :"+data.getString("email")+
                       "\ntelp :"+data.getString("telp");
               JOptionPane.showMessageDialog(null, "ID Anggota sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_alamat = data.getString("alamat");
               this.var_email = data.getString("email");
               this.var_telp = data.getString("telp");
           }
           else {
           PreparedStatement perintah = koneksiDB.prepareStatement(sql);
           perintah.setString(1, usr);
           perintah.setString(2, almt);
           perintah.setString(3, eml);
           perintah.setString(4, telp);
           perintah.executeUpdate();
           JOptionPane.showMessageDialog(null, "Berhasil disimpan");
           
                this.validasi = true;
                this.var_alamat = almt;
                this.var_email = eml;
                this.var_telp = telp;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
        
    }
    
    public void ubahCustSTS(String usr, String almt, String eml, String telp){
        try {
            String sqlUbah = "UPDATE customer SET alamat='" + almt + "', email='" + eml + "', telp='" + telp + "' WHERE username='" + usr + "'";
            Statement ubah = koneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahCustPST(String usr, String almt, String eml, String telp){
        try {
            String sqlUbah = "UPDATE customer SET alamat=?, email=?, telp=? WHERE username=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, almt);
            ubah.setString(2, eml);
            ubah.setString(3, telp);
            ubah.setString(4, usr);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusCustSTS(String usr) {
        try {
            String sqlHapus = "DELETE FROM customer WHERE username='" + usr + "'";
            Statement hapus = koneksiDB.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusCustPST(String usr) {
        try {
            String sqlHapus = "DELETE FROM customer WHERE username=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, usr);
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
    

