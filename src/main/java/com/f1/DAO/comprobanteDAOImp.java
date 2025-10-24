/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.DAO;

import com.f1.database.ConnectionSql;
import com.f1.entities.comprobante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 *
 * @author jljg
 */
public class comprobanteDAOImp extends ConnectionSql implements comprobanteDAO {

  
    @Override
    public int add(comprobante a) {
        Connection con = null;
        PreparedStatement pstmt;

        System.out.println("add");
      //  System.out.println(a.toString());

        int resp = 0;

        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);
            
            

            con = getConnection();
            con.setAutoCommit(true);
            pstmt = con.prepareStatement("INSERT INTO comprobante (identificador,cufe,fechaEmision,tipoComprobante,moneda, "
                    + "tipoEmisor,nitEmisor,nombreEmisor,subtotal,impuesto,total,status,tipoRegimen,nitReceptor,nombreReceptor,"
                    + "usuario,mailResponse,servicio, version,log_id,horaEmision,xmlB64,pdfB64,zipB64,fechaEnvio,impuestoComprobante,trm,facturaAAnular,"
                    + "codigogestionador, nitmandatario, DvMandatario ) "
                    + "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS);
            
            Timestamp tm = new Timestamp(a.getFechaEmision().getMillis());
            
            pstmt.setString(1, a.getIdentificador());
            pstmt.setString(2, a.getCufe());
//            pstmt.setTimestamp(3, java.sql.Timestamp.valueOf(a.getFechaEmision()));
            pstmt.setTimestamp(3, tm);
//            pstmt.setTimestamp(3, a.getFechaEmision());
            pstmt.setString(4, a.getTipoComprobante());
            pstmt.setString(5, a.getMoneda());
            pstmt.setString(6, a.getTipoEmisor());
            pstmt.setString(7, a.getNitEmisor());
            pstmt.setString(8, a.getNombreEmisor());
            pstmt.setDouble(9, a.getSubtotal());
            pstmt.setDouble(10, a.getImpuesto());
            pstmt.setDouble(11, a.getTotal());
            pstmt.setString(12, a.getStatus());
            pstmt.setString(13, a.getTipoRegimen());
            pstmt.setString(14, a.getNitReceptor());
            pstmt.setString(15, a.getNombreReceptor());
            pstmt.setString(16, a.getUsuario());
            pstmt.setString(17, a.getMailResponse());
            pstmt.setString(18, a.getServicio());
            pstmt.setString(19, a.getVersion());
            pstmt.setInt(20, a.getLog_id());
            pstmt.setString(21, a.getHoraEmision());
            pstmt.setString(22, a.getXmlB64());
            pstmt.setString(23, a.getPdfB64());
            pstmt.setString(24, a.getZipB64());
            pstmt.setTimestamp(25, java.sql.Timestamp.valueOf(formattedDate));
            pstmt.setDouble(26, a.getImpuestoComprobante());
            pstmt.setString(27, a.getTrm());
            pstmt.setString(28, a.getFacturaAAnular());
            pstmt.setString(29, a.getGestionador());
            pstmt.setString(30, a.getNitmandatario());
            pstmt.setString(31,  String.valueOf(a.getDvmandatario()));

            
           // System.out.println(a);
            
            //resp = pstmt.execute();
            pstmt.execute();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                resp = rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println("Error Comproante");
            e.printStackTrace();
        }

        return resp;
    }
    
    public boolean editComprobanteEmpresa(String cufe, int idEmpresa) {
       Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;

        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);

            con = getConnection();
            con.setAutoCommit(true);
            cstm = con.prepareCall("UPDATE comprobante set idEmpresaRadian=? where cufe=?");
            
            cstm.setInt(1, idEmpresa);
            cstm.setString(2, cufe);
            resp = cstm.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return resp;
    }
   
    public comprobante getByUUID(String cufe) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;

        comprobante row = null;

        try {

            con = getConnection();
            cstm = con.prepareStatement("SELECT * FROM  comprobante where cufe=?");
            cstm.setString(1, cufe);
            rs = cstm.executeQuery();

            if (rs.next()) {
                row = new comprobante();
                row.setId(rs.getInt("id"));
                row.setIdentificador(rs.getString("identificador"));
                row.setMailResponse(rs.getString("mailResponse"));
                row.setCufe(rs.getString("cufe")); 
                row.setXmlB64(rs.getString("xmlB64"));
            }

        } catch (Exception e) {
            row = null;
            System.out.println("Error");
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
    public comprobante getByCufe(String cufe) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;

        comprobante row = null;

        try {

            con = getConnection();
            cstm = con.prepareStatement("SELECT id, identificador, mailResponse, cufe, error FROM  comprobante where cufe=?");
            cstm.setString(1, cufe);
            rs = cstm.executeQuery();

            if (rs.next()) {
                row = new comprobante();
                row.setId(rs.getInt("id"));
                row.setIdentificador(rs.getString("identificador"));
                row.setMailResponse(rs.getString("mailResponse"));
                row.setCufe(rs.getString("cufe"));  
                row.setError(rs.getString("error"));
            }

        } catch (Exception e) {
            row = null;
            System.out.println("Error");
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
    public boolean edit(comprobante c) {
       Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;

        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);

            con = getConnection();
            con.setAutoCommit(true);
            cstm = con.prepareCall("UPDATE comprobante set error=?,status=? where id=?");
           
          //  cstm = con.prepareCall("UPDATE comprobante set error=? where id=?");
            
            cstm.setString(1, c.getError());
           cstm.setString(2, c.getStatus());
            cstm.setInt(3, c.getId());
//            cstm.setString(2, c.getSubject());
//            cstm.setString(3, logs.getXml());
//            cstm.setString(4, logs.getPdf());
//            cstm.setTimestamp(5, java.sql.Timestamp.valueOf(formattedDate));
//            cstm.setString(6, logs.getNote());
//            cstm.setInt(7, logs.getStatus_id());
//            cstm.setInt(8, logs.getId());
            resp = cstm.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return resp;
    }

    @Override
    public boolean delete(comprobante a) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<comprobante> getAll() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public comprobante getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

   

}
