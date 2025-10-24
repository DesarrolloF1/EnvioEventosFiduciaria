/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.DAO;


import com.f1.database.ConnectionSql;
import com.f1.entities.Logs;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jljg
 */
public class LogsDAOImp extends ConnectionSql implements LogsDAO {

    
    @Override
    public int add(Logs logs) {
        Connection con = null;
        PreparedStatement pstmt;

        int resp = 0;

        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);

            System.out.println("IN_INSERT:" + logs.toString());
            con = getConnection();
            con.setAutoCommit(true);
            pstmt = con.prepareStatement("INSERT INTO logs (origen,origencorreo,subject,xml,pdf,anexos,note,nit_emisor, idmail, mail) values(?,?,?,?,?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, "API");
            pstmt.setString(2, logs.getCorreoorigen());
            pstmt.setString(3, "CARGA API");
            pstmt.setString(4, logs.getXml());
            pstmt.setString(5, logs.getPdf());
            pstmt.setString(6, logs.getAnexos());
            pstmt.setString(7, logs.getNote());
            pstmt.setString(8, logs.getNit_emisor());
            pstmt.setInt(9, logs.getIdCorreo());
            pstmt.setString(10, logs.getCorreoLectura());
//            pstmt.setString(11, logs.getUUIDd());

            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                resp = rs.getInt(1);
            }

            //numero = stmt.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);
        } catch (Exception e) {
            System.out.println("Error add");
            e.printStackTrace();
        }

        return resp;
    }

    @Override
    public boolean edit(Logs logs) {
        Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;

        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);

            con = getConnection();
            con.setAutoCommit(true);
            cstm = con.prepareCall("UPDATE logs set origen=?,subject=?,xml=?,pdf=?,executed_at=?,note=?,status_id=?,nit_emisor=? where id=?");
            cstm.setString(1, logs.getOrigen());
            cstm.setString(2, logs.getSubject());
            cstm.setString(3, logs.getXml());
            cstm.setString(4, logs.getPdf());
            cstm.setTimestamp(5, java.sql.Timestamp.valueOf(formattedDate));
            cstm.setString(6, logs.getNote());
            cstm.setInt(7, logs.getStatus_id());
            cstm.setString(8, logs.getNit_emisor());
//            cstm.setString(9, logs.getUUIDd());
            cstm.setInt(9, logs.getId());

            resp = cstm.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return resp;
    }

    @Override
    public boolean delete(Logs logs) {
        Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;

        try {
            con = getConnection();
            con.setAutoCommit(true);
            cstm = con.prepareCall("DELETE FROM logs where id=?");
            cstm.setInt(1, logs.getId());

            resp = cstm.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return resp;
    }

    @Override
    public List<Logs> getAll() {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;

        List<Logs> lista = null;

        try {
            lista = new ArrayList<>();
            con = getConnection();
            cstm = con.prepareCall("SELECT * FROM logs");

            rs = cstm.executeQuery();

            Logs logs1 = null;

            while (rs.next()) {
                logs1 = new Logs();
                lista.add(logs1);

            }

        } catch (Exception e) {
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
        return lista;
    }

    @Override
    public List<Logs> getAllPends() {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;

        List<Logs> lista = null;

        try {
            lista = new ArrayList<>();
            con = getConnection();

               cstm = con.prepareCall("SELECT id, origen, subject,xml,pdf,anexos, origencorreo  FROM logs WHERE status_id=1 and (pdf is not null or xml is not null or anexos is not null)");
          //  cstm = con.prepareCall("SELECT id, origen, subject,xml,pdf,anexos, origencorreo  FROM logs WHERE status_id=1 and  origencorreo <> 'recepcionbanco@factura1.com.co'") ;

        //    cstm = con.prepareCall("SELECT * FROM logs  WHERE id = (276497)");
            //    cstm = con.prepareCall("SELECT * FROM " + TABLE + " WHERE id in (416)");
            // cstm = con.prepareCall("SELECT * FROM " + TABLE + " WHERE id in (10440)");
            rs = cstm.executeQuery();

            Logs logs1 = null;

            while (rs.next()) {
                logs1 = new Logs();
                logs1.setId(rs.getInt("id"));
                logs1.setOrigen(rs.getString("origen"));
                logs1.setSubject(rs.getString("subject"));
                logs1.setXml(rs.getString("xml"));
                logs1.setPdf(rs.getString("pdf"));
                logs1.setAnexos(rs.getString("anexos"));
                logs1.setCorreoorigen(rs.getString("origencorreo"));
                lista.add(logs1);
            }

        } catch (Exception e) {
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
        return lista;
    }

    @Override
    public Logs getById(Integer id) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;

        Logs row = null;

        try {
            row = new Logs();
            con = getConnection();
            cstm = con.prepareStatement("SELECT * FROM logs where id=?");
            cstm.setInt(1, id);
            rs = cstm.executeQuery();

            row = new Logs();

            if (rs.next()) {
                row.setId(rs.getInt("id"));
                row.setOrigen(rs.getString("origen"));
                row.setSubject(rs.getString("subject"));
                row.setXml(rs.getString("xml"));
                row.setPdf(rs.getString("pdf"));
                row.setNote(rs.getString("note"));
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
