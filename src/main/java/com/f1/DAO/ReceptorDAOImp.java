/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.DAO;

import com.f1.database.ConnectionSql;
import com.f1.entities.Receptor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author jljg
 */

public class ReceptorDAOImp extends ConnectionSql implements ReceptorDAO {

    

     @Override
    public Receptor getReceptor(String provider) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;

        Receptor row = null;
        
        try {
            con = getConnection();
            cstm = con.prepareStatement("SELECT * FROM Receptor where nit=?");
            cstm.setString(1, provider);
            rs = cstm.executeQuery();

            if (rs.next()) {
                row = new Receptor();
                row.setId(rs.getInt("id"));
                row.setNombre(rs.getString("nombre"));
                row.setNit(rs.getString("nit"));
                row.setTipoRegimen(rs.getString("tipoRegimen"));
                row.setTipoReceptor(rs.getString("tipoReceptor"));
                row.setMail(rs.getString("mail"));
                row.setTelefono(rs.getString("telefono"));
                row.setLeyenda1(rs.getString("leyenda1"));
                row.setLeyenda2(rs.getString("leyenda2"));
            }

        } catch (Exception e) {
            row = null;
            System.out.println("Error Repeptor");
            e.printStackTrace();
        }finally {
            try {
                if (getConnection() != null) {
                    getConnection().close();
                }
                if (rs != null) {
                    rs.close();
                }
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }
        }

        return row;
    }
    
    
    @Override
    public int add(Receptor a) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean edit(Receptor a) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean delete(Receptor a) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<Receptor> getAll() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Receptor getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
//      ConnectionSql conection = new ConnectionSql();
//    String TABLE = "dbo.logs";

   
}