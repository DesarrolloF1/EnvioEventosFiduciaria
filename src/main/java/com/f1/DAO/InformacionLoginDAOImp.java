/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.DAO;

import com.f1.database.ConnectionSql;
import com.f1.entities.InformacionLogin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author jljg
 */
public class InformacionLoginDAOImp extends ConnectionSql implements InformacionLoginDAO {

    @Override
    public int add(InformacionLogin a) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean edit(InformacionLogin a) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean delete(InformacionLogin a) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<InformacionLogin> getAll() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public InformacionLogin getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public InformacionLogin getByNumeroDocumento(String nitReceptor) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;

        InformacionLogin row = null;

        try {
            row = new InformacionLogin();
            con = getConnection();
            cstm = con.prepareStatement("SELECT * FROM InformacionLogin where numeroDocumento=?");
            cstm.setString(1, nitReceptor);
            rs = cstm.executeQuery();

            if (rs.next()) {
                //row.setIdDataForm(rs.getInt("id"));
                row.setCorreoAcuse(rs.getString("correoAcuse"));
                row.setUsuario(rs.getString("usuario"));
            }

        } catch (Exception e) {
            System.out.println("Error");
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

}
