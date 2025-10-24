package com.f1.DAO;

import com.f1.database.ConnectionSql;
import com.f1.entities.eventos;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class eventosDAOImp extends ConnectionSql implements eventosDAO {

    public int add(eventos a) {
        Connection con = null;
        System.out.println("add");
        int resp = 0;
        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);
            con = getConnection();
            con.setAutoCommit(true);
            PreparedStatement pstmt = con.prepareStatement("INSERT INTO eventos (tipo,uuid,status,xmlF1,dian, cufe, created_at) values(?,?,?,?,?,?,?)", 1);
            pstmt.setString(1, a.getTipo());
            pstmt.setString(2, a.getUuid());
            pstmt.setString(3, a.getStatus());
            pstmt.setString(4, a.getXmff1());
            pstmt.setString(5, a.getDian());
            pstmt.setString(6, a.getCufe());
            pstmt.setString(7, formattedDate);
            pstmt.execute();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                resp = rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("Error eventos");
            e.printStackTrace();
        }
        return resp;
    }

    public int getIdEmpresaFromRadian(String nitReceptor) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;
        int idEmpresa = 0;
        try {
            con = getConnectionRadian();
            cstm = con.prepareCall("SELECT id FROM Empresas WHERE nit = ?");
            cstm.setString(1, nitReceptor);
            rs = cstm.executeQuery();
            while (rs.next()) {
                idEmpresa = Integer.valueOf(rs.getString("id"));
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
        return idEmpresa;
    }

    public boolean edit(eventos c) {
        System.out.println("Actualiza evento " + c.getId());
        System.out.println("Propuesta " + c.getEnviaPropuesta());
        Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;
        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);
            con = getConnection();
            con.setAutoCommit(true);
//            cstm = con.prepareCall("UPDATE eventos set StausId=1, xmlF1=?, status=?,dian=? , cufe= ?, StatusCode=?, Descripcion=?, Mensaje=?, Valido=?, XmlBase64Bytes=?, XmlDocumentKey =?, enviaPropuesta=? where id=?");
            cstm = con.prepareCall("UPDATE eventos set StausId=1, xmlF1=?, status=?,dian=? , cufe= ?, StatusCode=?, Descripcion=?, Mensaje=?, Valido=?, XmlBase64Bytes=?, XmlDocumentKey =? where id=?");
            cstm.setString(1, c.getXmff1());
            cstm.setString(2, c.getStatus());
            cstm.setString(3, c.getDian());
            cstm.setString(4, c.getCufe());
            cstm.setString(5, c.getStatusCode());
            cstm.setString(6, c.getDescripcion());
            cstm.setString(7, c.getMensaje());
            cstm.setString(8, c.getValido());
            cstm.setString(9, c.getXml());
            cstm.setString(10, c.getXmlDocumentKey());
//            cstm.setString(11, c.getEnviaPropuesta());
            cstm.setInt(11, c.getId().intValue());
            resp = cstm.execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resp;
    }

    public boolean edit2(eventos c) {
        Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;
        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);
            con = getConnection();
            con.setAutoCommit(true);
            cstm = con.prepareCall("UPDATE eventos set StausId=1, xmlF1=?, status=?,dian=? , cufe= ?, StatusCode=?, Descripcion=?, Mensaje=?, Valido=?, XmlBase64Bytes=?, XmlDocumentKey =? where tipo = '030' and uuid=?");
            cstm.setString(1, c.getXmff1());
            cstm.setString(2, c.getStatus());
            cstm.setString(3, c.getDian());
            cstm.setString(4, c.getCufe());
            cstm.setString(5, c.getStatusCode());
            cstm.setString(6, c.getDescripcion());
            cstm.setString(7, c.getMensaje());
            cstm.setString(8, c.getValido());
            cstm.setString(9, c.getXml());
            cstm.setString(10, c.getXmlDocumentKey());
            cstm.setString(11, c.getUuid());
            resp = cstm.execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resp;
    }

    public boolean edit3(eventos c) {
        Connection con = null;
        PreparedStatement cstm = null;
        boolean resp = true;
        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDate = myDateObj.format(myFormatObj);
            con = getConnection();
            con.setAutoCommit(true);
            cstm = con.prepareCall("UPDATE eventos set StausId=45  where id=?");
            cstm.setInt(1, c.getId().intValue());
            resp = cstm.execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resp;
    }

    public boolean delete(eventos a) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public List<eventos> getEv20xEv30() {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;
        List<eventos> lista = null;
        try {
            lista = new ArrayList<>();
            con = getConnection();
            //Prod update
            cstm = con.prepareCall("SELECT t1.cufe, MAX(t1.id) AS id, max(t1.tipo) as tipo, max(t1.uuid) as uuid, max(idCodReclamo) as idCodReclamo, max(t1.created_at) as created_at\n"
                    + "FROM eventos t1\n"
                    + "INNER JOIN \n"
                    + "(SELECT cufe FROM eventos WHERE tipo = '030' and created_at > '2022-01-01 23:59:00.000' and created_at < DATEADD(HOUR, -72, SYSDATETIME())) t2 ON t1.cufe = t2.cufe\n"
                    + "WHERE \n"
                    + "NOT EXISTS (SELECT 1 FROM eventos WHERE  tipo = '031'  AND cufe = t1.cufe) and  \n"
                    + "NOT EXISTS (SELECT 1 FROM eventos WHERE  tipo = '032'  AND cufe = t1.cufe) and  \n"
                    + "NOT EXISTS (SELECT 1 FROM eventos WHERE  tipo = '033'  AND cufe = t1.cufe) \n"
                    + "and t1.tipo='030'\n"
                    + "GROUP BY t1.cufe");
            //ProdBack
//            cstm = con.prepareCall("SELECT t1.cufe, MAX(t1.id) AS id, max(t1.tipo) as tipo, max(t1.uuid) as uuid,"
//                    + "max(idCodReclamo) as idCodReclamo, max(t1.created_at) as created_at\n"
//                    + "FROM eventos t1		\n"
//                    + "INNER JOIN (\n"
//                    + "  SELECT cufe\n"
//                    + "  FROM eventos\n"
////                    + "  WHERE tipo = '032' and created_at > '2023-04-14 23:59:00.000' and created_at < DATEADD(day, -3, CONVERT (date, SYSDATETIME()))\n"
//                    + "  WHERE tipo = '032' and created_at > '2023-04-14 23:59:00.000' and created_at < DATEADD(HOUR, -72, SYSDATETIME())\n"
//                    + ") t2 ON t1.cufe = t2.cufe\n"
//                    + "WHERE NOT EXISTS (\n"
//                    + "  SELECT 1\n"
//                    + "  FROM eventos\n"
//                    + "  WHERE  tipo = '033'  AND cufe = t1.cufe\n"
//                    + ") and NOT EXISTS (\n"
//                    + "  SELECT 1\n"
//                    + "  FROM eventos\n"
//                    + "  WHERE  tipo = '031'  AND cufe = t1.cufe\n"
//                    + ") and t1.tipo='032'\n"
//                    + "GROUP BY t1.cufe");
            //cstm = con.prepareCall("SELECT top 1000 id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE (StausId=0 or StausId is null)  and tipo in ('030','031','032','033') order by 1 desc ");
            //cstm = con.prepareCall("SELECT TOP 5  id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE (StausId=0 or StausId is null)  and tipo in ('030','031','032','033') order by 1 ");
            //cstm = con.prepareCall("SELECT  id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE cufe = '8cf5956dfda01d326fa0a3b75107765a79988b4f79c6676ac3c971a493610415aabf11726e1341fb824d8e6d49ee12a9'");
            //cstm = con.prepareCall("SELECT  id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE Cufe = '5995592af4e279ba5f38e19e852f1351a5e63d3f2b982e8b1d27aaa2b0c198acf5cc1a13adecc7aed86db5d16be590fd' ");
            rs = cstm.executeQuery();
            eventos eventos1 = null;
            while (rs.next()) {
                eventos1 = new eventos();
                eventos1.setId(Integer.valueOf(rs.getInt("id")));
                eventos1.setTipo(rs.getString("tipo"));
                eventos1.setUuid(rs.getString("uuid"));
                eventos1.setCufe(rs.getString("cufe"));
                eventos1.setIdCodReclamo(rs.getString("idCodReclamo"));
                eventos1.setCreatedat(rs.getTimestamp("created_at"));
                lista.add(eventos1);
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

    public List<eventos> getAll() {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;
        List<eventos> lista = null;
        try {
            lista = new ArrayList<>();
            con = getConnection();
            //Prod
            cstm = con.prepareCall("SELECT id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE (StausId=0 or StausId is null)  and tipo in ('030','031','032','033') order by tipo");
            //cstm = con.prepareCall("SELECT top 1000 id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE (StausId=0 or StausId is null)  and tipo in ('030','031','032','033') order by 1 desc ");
            //cstm = con.prepareCall("SELECT TOP 5  id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE (StausId=0 or StausId is null)  and tipo in ('030','031','032','033') order by 1 ");
            //cstm = con.prepareCall("SELECT  id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE cufe = '8cf5956dfda01d326fa0a3b75107765a79988b4f79c6676ac3c971a493610415aabf11726e1341fb824d8e6d49ee12a9'");
//            cstm = con.prepareCall("SELECT  id, tipo, uuid, cufe, idCodReclamo, created_at FROM eventos with (nolock)  WHERE id = 5231");
            rs = cstm.executeQuery();
            eventos eventos1 = null;
            while (rs.next()) {
                eventos1 = new eventos();
                eventos1.setId(Integer.valueOf(rs.getInt("id")));
                eventos1.setTipo(rs.getString("tipo"));
                eventos1.setUuid(rs.getString("uuid"));
                eventos1.setCufe(rs.getString("cufe"));
                eventos1.setIdCodReclamo(rs.getString("idCodReclamo"));
                eventos1.setCreatedat(rs.getTimestamp("created_at"));
                lista.add(eventos1);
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

    public String getPrefijoEvento(String tipoEvento) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;
        eventos row = null;
        String Resp = "";
        try {
            con = getConnection();
            cstm = con.prepareStatement("SELECT prefijo FROM prefijoEventos where tipo=?");
            cstm.setString(1, tipoEvento);
            rs = cstm.executeQuery();
            if (rs.next()) {
                Resp = rs.getString("prefijo");
            }
        } catch (SQLException e) {
            row = null;
            System.out.println("Error");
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
        return Resp;
    }

    public eventos getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public eventos getevento(String cufe) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;
        eventos row = null;
        try {
            con = getConnection();
            cstm = con.prepareStatement("SELECT * FROM  eventos where cufe=?");
            cstm.setString(1, cufe);
            rs = cstm.executeQuery();
            if (rs.next()) {
                row = new eventos();
                row.setId(Integer.valueOf(rs.getInt("id")));
                row.setTipo(rs.getString("tipo"));
                row.setUuid(rs.getString("uuid"));
                row.setStatus(rs.getString("status"));
                row.setXmff1(rs.getString("xmlF1"));
                row.setDian(rs.getString("dian"));
                row.setCufe(rs.getString("cufe"));
            }
        } catch (SQLException e) {
            row = null;
            System.out.println("Error");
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
        return row;
    }

    public eventos geteventoByCufeTipo(String cufe, String tipo) {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;
        eventos row = null;
        try {
            con = getConnection();
            cstm = con.prepareStatement("SELECT id, tipo, uuid, StatusCode, xmlF1, dian, cufe FROM eventos with(nolock) where cufe=? and tipo=?");
            cstm.setString(1, cufe);
            cstm.setString(2, tipo);
            rs = cstm.executeQuery();
            if (rs.next()) {
                row = new eventos();
                row.setId(Integer.valueOf(rs.getInt("id")));
                row.setTipo(rs.getString("tipo"));
                row.setUuid(rs.getString("uuid"));
                row.setStatus(rs.getString("StatusCode"));
                row.setXmff1(rs.getString("xmlF1"));
                row.setDian(rs.getString("dian"));
                row.setCufe(rs.getString("cufe"));
            }
        } catch (SQLException e) {
            row = null;
            System.out.println("Error");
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
        return row;
    }

    public String geteventoUUID(String UUID, String CUFE) throws Exception {
        Connection con = null;
        PreparedStatement cstm = null;
        ResultSet rs = null;
        eventos row = null;
        String Resp = "";
        try {
            con = getConnection();
            cstm = con.prepareStatement("SELECT xmlF1 FROM  eventos where uuid=? and tipo ='090'");
            cstm.setString(1, UUID);
            rs = cstm.executeQuery();
            if (rs.next()) {
                Resp = rs.getString("xmlF1");
            }
        } catch (SQLException e) {
            row = null;
            System.out.println("Error");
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
        if ("".equals(Resp))
      try {
            con = getConnection();
            cstm = con.prepareStatement("SELECT c.xmlb64 FROM  eventos with(nolock) e inner join comprobante c on (e.cufe = c.cufe) where e.uuid=? and tipo ='091'");
            cstm.setString(1, UUID);
            rs = cstm.executeQuery();
            if (rs.next()) {
                Resp = decode(rs.getString("xmlb64"));
            }
        } catch (SQLException e) {
            row = null;
            System.out.println("Error");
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
        if ("".equals(Resp) && !"".equals(CUFE))
      try {
            con = getConnection();
            cstm = con.prepareStatement("SELECT xmlb64 FROM  comprobante where cufe=?");
            cstm.setString(1, CUFE);
            rs = cstm.executeQuery();
            if (rs.next()) {
                Resp = rs.getString("xmlb64");
                if (!Resp.startsWith("{\"St")) {
                    Resp = decode(rs.getString("xmlb64"));
                } else {
                    Resp = "";
                }
            }
        } catch (SQLException e) {
            row = null;
            System.out.println("Error");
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
        return Resp;
    }

    public static String decode(String value) throws Exception {
        byte[] decodedValue = Base64.getDecoder().decode(value);
        return new String(decodedValue, StandardCharsets.UTF_8);
    }
}
