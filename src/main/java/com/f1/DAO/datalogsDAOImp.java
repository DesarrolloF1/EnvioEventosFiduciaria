package com.f1.DAO;

import com.f1.database.ConnectionSql;
import com.f1.entities.datalogs;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class datalogsDAOImp extends ConnectionSql implements datalogsDAO {

    public List<datalogs> getAllPends() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int add(datalogs a) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public boolean edit(datalogs a) {
        Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;
        try {
            con = getConnection();
            con.setAutoCommit(true);
            cstm = con.prepareCall("UPDATE datalogs set status=? where id=?");
            cstm.setString(1, a.getStatus());
            cstm.setInt(2, a.getId());
            resp = cstm.execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resp;
    }

    public boolean edit2(datalogs a) {
        Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;
        try {
            con = getConnection();
            con.setAutoCommit(true);
            cstm = con.prepareCall("UPDATE datalogs set NitReceptor=?, Identificador=? where id=?");
            cstm.setString(1, a.getCbc_CompanyIDA());
            cstm.setString(2, a.getCbc_ID());
            cstm.setInt(3, a.getId());
            resp = cstm.execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resp;
    }

    public boolean delete(datalogs a) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public List<datalogs> getAll() {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;
        List<datalogs> lista = null;
        try {
            lista = new ArrayList<>();
            con = getConnection();
            cstm = con.prepareCall("SELECT * FROM datalogs  WHERE (status=1 or status is null ) ");
//            cstm = con.prepareCall("SELECT TOP 1 * FROM datalogs  WHERE (status=1 or status is null ) ");
            rs = cstm.executeQuery();
            datalogs datalogs1 = null;
            while (rs.next()) {
                datalogs1 = new datalogs();
                datalogs1.setId(rs.getInt("id"));
                datalogs1.setUUID(rs.getString("uuid"));
                datalogs1.setZip(rs.getString("zip64"));
                lista.add(datalogs1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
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
            } catch (Exception exception) {
            }
        }
        return lista;
    }

    public datalogs getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
