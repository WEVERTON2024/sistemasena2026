/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bean.WssUsuarios;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import teste.JdbcCrud;

/**
 *
 * @author u07498610108
 */
public class DaoWssUsuarios extends DaoAbstract {
    
    @Override
    public void insert(Object object) {
        WssUsuarios wssUsuarios = (WssUsuarios) object;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url, user, password;
            url = "jdbc:mysql://10.7.0.51:33062/db_weverton_sena";
            user = "weverton_sena";
            password = "weverton_sena";
            Connection cnt;
            cnt = DriverManager.getConnection(url, user, password);
            String sql = "insert into erp_usuarios values (?,?,?,?,?,?,?,?)";
            PreparedStatement pst = cnt.prepareStatement( sql );
            pst.setInt(1, wssUsuarios.getIdwss_usuarios());
            pst.setString(2, wssUsuarios.getNome());
            pst.setString(3, wssUsuarios.getApelido());
            pst.setString(4, wssUsuarios.getCpf());
            pst.setDate(5, null);
            pst.setString(6, wssUsuarios.getSenha());
            pst.setInt(7, wssUsuarios.getNivel());
            pst.setString(8, wssUsuarios.getAtivo());
            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

   
   

    @Override
    public Object list(int id) {

        return null;

    }

    @Override
    public Object listAll() {

        return null;

    }
    
 
}