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
public class crudtransaksi {
    private String database = "pbo_2310010110";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public String  var_sts ,var_usr= null;
    public boolean validasi = false;
    
    public crudtransaksi(){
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
                model.addColumn("idtransaksi"); 
                model.addColumn("status");
                model.addColumn("user");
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
    
    public void simpanTranSTS(String id, String sts, String usr){
        try {
           String cekPrimary = "SELECT * FROM  transaksi WHERE idtransaksi='"+id+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nstatus : "+data.getString("status")+
                       "\nuser :"+data.getString("user");
               JOptionPane.showMessageDialog(null, "id transaksi sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_sts = data.getString("status");
               this.var_usr = data.getString("user");
           }
           else{
               String sql = "INSERT INTO transaksi VALUES"
                   + "('"+id+"', '"+sts+"', '"+usr+"')";
           
           Statement perintah = koneksiDB.createStatement();
           perintah.execute(sql);
           JOptionPane.showMessageDialog(null, "berhasil disimpan");
           
               this.validasi = false;
               this.var_sts = null;
               this.var_usr = null;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void simpanTranPST(String id, String sts, String usr){
        try {
           String sql = "INSERT INTO transaksi (idtransaksi, status, user) value(?, ?, ?)";
           String cekPrimary = "SELECT * FROM  transaksi WHERE idtransaksi='"+id+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nstatus : "+data.getString("status")+
                       "\nuser :"+data.getString("user");
               JOptionPane.showMessageDialog(null, "id transaksi sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_sts = data.getString("status");
               this.var_usr = data.getString("user");
           }
           else {
           PreparedStatement perintah = koneksiDB.prepareStatement(sql);
           perintah.setString(1, id);
           perintah.setString(2, sts);
           perintah.setString(3, usr);
           perintah.executeUpdate();
           JOptionPane.showMessageDialog(null, "Berhasil disimpan");
           
                this.validasi = true;
                this.var_sts = sts;
                this.var_usr = usr;
           }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
        
    }
    
    public void ubahTranSTS(String id, String sts, String usr ){
        try {
            String sqlUbah = "UPDATE transaksi SET status='" + sts + "', user='" + usr +  "'WHERE idtransaksi='" + id + "'";
            Statement ubah = koneksiDB.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahTranPST(String id, String sts, String usr){
        try {
            String sqlUbah = "UPDATE transaksi SET status=?, user=? WHERE idtransaksi=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, sts);
            ubah.setString(2, usr);
            ubah.setString(3, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusTranSTS(String id) {
        try {
            String sqlHapus = "DELETE FROM transaksi WHERE idtransaksi='" + id + "'";
            Statement hapus = koneksiDB.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusTranPST(String id) {
        try {
            String sqlHapus = "DELETE FROM transaksi WHERE idtransaksi=?";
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
    

