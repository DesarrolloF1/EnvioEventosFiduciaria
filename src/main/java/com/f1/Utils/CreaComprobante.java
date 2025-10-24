package com.f1.Utils;

import com.f1.database.AppFactory;
import com.f1.entities.InformacionLogin;
import com.f1.entities.Logs;
import com.f1.entities.Receptor;
import com.f1.entities.comprobante;
import com.f1.entities.datalogs;
import com.f1.entities.eventos;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Date;
import org.apache.commons.io.IOUtils;
import org.joda.time.DateTime;
import org.json.JSONException;

public class CreaComprobante {

    public static void addComproban(datalogs dtl, String prefijoEvento) throws ParseException, NoSuchAlgorithmException, FileNotFoundException, JSONException, Exception {
        AppFactory app = new AppFactory();
        Logs logs = new Logs();
        comprobante comprobanteA = new comprobante();
        eventos Eventos = new eventos();
        datalogs DataLogs = new datalogs();
        Acuses1 GenEventos = new Acuses1();
        Receptor pro = app.receptorDAO().getReceptor(dtl.getCbc_CompanyIDA());
        if (pro != null) {
            comprobante comp = app.comprobanteDAO().getByCufe(dtl.getCbc_UUID());
            logs.setNit_emisor(dtl.getCbc_CompanyID());
            if (comp != null) {
                logs.setUUIDd(dtl.getUUID());
                logs.setStatus_id(3);
                logs.setNote("Documento ya ha sido procesado");
                System.out.println("Documento ya ha sido procesado");
                app.logsDAO().add(logs);
                Eventos.setCufe(dtl.getCbc_UUID());
                Eventos.setStatus("Documento ya ha sido procesado");
                Eventos.setTipo("091");
                Eventos.setUuid(dtl.getUUID());
                app.eventosDAO().add(Eventos);
                dtl.setStatus("3");
                app.datalogsDAO().edit(dtl);
            } else {
                System.out.println("Valido Fiscalmente");
                logs.setStatus_id(2);
                logs.setNote("Valido fiscalmente");
                logs.setUUIDd(dtl.getUUID());
                app.logsDAO().add(logs);
                comprobanteA.setIdentificador(dtl.getCbc_ID());
                comprobanteA.setCufe(dtl.getCbc_UUID());
                comprobanteA.setNitEmisor(dtl.getCbc_CompanyID());
                comprobanteA.setNombreEmisor(dtl.getCbc_RegistrationName());
                comprobanteA.setTipoRegimen("31");
                DateTime dt = new DateTime(dtl.getCbc_IssueDate());
                comprobanteA.setFechaEmision(dt);
                comprobanteA.setMoneda("COP");
                comprobanteA.setTipoComprobante(dtl.getCbc_InvoiceTypeCode());
                try {
                    comprobanteA.setSubtotal(Double.parseDouble(dtl.getCbc_TaxExclusiveAmount()));
                } catch (Exception e) {
                    comprobanteA.setSubtotal(0.0D);
                }
                try {
                    comprobanteA.setImpuesto(Double.parseDouble(dtl.getCbc_TaxAmount()));
                } catch (Exception e) {
                    comprobanteA.setImpuesto(0.0D);
                }
                try {
                    comprobanteA.setTotal(Double.parseDouble(dtl.getCbc_PayableAmount()));
                } catch (Exception e) {
                    comprobanteA.setTotal(0.0D);
                }
                comprobanteA.setTipoEmisor("31");
                comprobanteA.setNitReceptor(dtl.getCbc_CompanyIDA());
                comprobanteA.setNombreReceptor(dtl.getCbc_RegistrationNameA());
                comprobanteA.setUsuario("API");
                comprobanteA.setServicio("API");
                comprobanteA.setVersion("DIAN 2.1: Factura Electrde Venta");
                comprobanteA.setLog_id(logs.getId());
                comprobanteA.setHoraEmision(dtl.getCbc_IssueTime());
                comprobanteA.setGestionador("");
                comprobanteA.setNitmandatario("");
                comprobanteA.setDvmandatario(0);
                String bas = dataToBase64(dtl.getAD());
                comprobanteA.setXmlB64(bas);
                comprobanteA.setError("Valido fiscalmente");
                try {
                    comprobanteA.setImpuestoComprobante(Double.parseDouble(dtl.getCbc_TaxAmount()));
                } catch (Exception e) {
                    comprobanteA.setImpuestoComprobante(0.0D);
                }
                comprobanteA.setStatus("1");
                comprobanteA.setTrm("1");
                InformacionLogin info = app.informacionLoginDAO().getByNumeroDocumento(dtl.getCbc_CompanyID());
                String email = "";
                if (info.getCorreoAcuse() != null) {
                    email = info.getCorreoAcuse();
                    System.out.println(pro.toString());
                    System.out.println("loginEmail-EMAIL");
                } else {
                    email = pro.getMail();
                    System.out.println("rowacouse-EMAIL");
                }
                System.out.println("EMAIL:" + email);
                comprobanteA.setMailResponse(email);
                int comprobante_id = app.comprobanteDAO().add(comprobanteA);
                System.out.println("Comprobante ID: " + comprobante_id);
                System.out.println("Result Provider");
                System.out.println(pro.toString());
                System.out.println("Label " + pro.getId());
                System.out.println("EDIT:" + logs.toString());
                app.logsDAO().edit(logs);
                Eventos.setCufe(dtl.getCbc_UUID());
                Eventos.setStatus("Carga correcta");
                Eventos.setTipo("090");
                Eventos.setUuid(dtl.getUUID());
                Eventos.setXmff1(dtl.getAD());
                app.eventosDAO().add(Eventos);
                LocalDateTime myDateObj = LocalDateTime.now();
                DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                String formattedDate = myDateObj.format(myFormatObj);
                DateTimeFormatter myFormattime = DateTimeFormatter.ofPattern("hh:mm:ss");
                String formattedTime = myDateObj.format(myFormattime) + "-05:00";
                Date utilDate = Date.from(myDateObj.toInstant(ZoneOffset.UTC));
                Eventos.setXmff1(GenEventos.Evento030(dtl.getCbc_ID(), formattedDate, formattedTime, dtl.getCbc_CompanyIDA(), dtl.getCbc_CompanyID(), "030", dtl
                        .getCbc_ID(), dtl.getCbc_InvoiceTypeCode(), "96031", dtl.getCbc_RegistrationNameA(), dtl.getCbc_RegistrationName(), dtl
                        .getCbc_UUID(), dtl.getCbc_CompanyID_schemeID(), dtl.getCbc_CompanyID_schemeName(), dtl.getCbc_CompanyIDEM_schemeID(), dtl
                        .getCbc_CompanyIDEM_schemeName(), utilDate, prefijoEvento));
                String archivoZIP = generarXML(Eventos.getXmff1(), dtl);
                InputStream inputStream = null;
                inputStream = new FileInputStream(archivoZIP);
                String zipBase64 = codificarFileEnBase64(inputStream);
                EnviarV2DIAN env = new EnviarV2DIAN();
                eventos ResulV2Envio = new eventos();
                Eventos = EnviarV2DIAN.EnvioFACF1(dtl.getCbc_UUID(), archivoZIP, dtl.getCbc_UUID(), zipBase64, Eventos);
                Eventos.setCufe(dtl.getCbc_UUID());
                Eventos.setStatus("Reportado");
                Eventos.setTipo("030");
                Eventos.setStatus("1");
                app.eventosDAO().add(Eventos);
                app.eventosDAO().edit2(Eventos);
                dtl.setStatus("2");
                app.datalogsDAO().edit(dtl);
            }
        } else {
            Eventos.setCufe(dtl.getCbc_UUID());
            Eventos.setStatus("No existe el Receptor");
            Eventos.setTipo("092");
            Eventos.setUuid(dtl.getUUID());
            app.eventosDAO().add(Eventos);
            logs.setUUIDd(dtl.getUUID());
            logs.setStatus_id(4);
            logs.setNote("No existe el Receptor");
            app.logsDAO().add(logs);
            System.out.println("Receptor no existe");
            dtl.setStatus("4");
            app.datalogsDAO().edit(dtl);
        }
    }

    public static void UpdateAcuse(eventos eve, datalogs dtl, String prefijoEvento) throws ParseException, NoSuchAlgorithmException, FileNotFoundException, JSONException, Exception {
        AppFactory app = new AppFactory();
        Logs logs = new Logs();
//        comprobante comprobanteA = new comprobante();
//        datalogs DataLogs = new datalogs();
        Acuses1 GenEventos = new Acuses1();
        logs.setNit_emisor(dtl.getCbc_CompanyID());

        LocalDateTime myDateObj = LocalDateTime.ofInstant(dtl.getFechaacuse030().toInstant(), ZoneId.of("GMT-5"));
        System.out.println("antes del formato: " + myDateObj);
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = myDateObj.format(myFormatObj);

        myDateObj = LocalDateTime.now();

        DateTimeFormatter myFormattime = DateTimeFormatter.ofPattern("hh:mm:ss");
        String formattedTime = myDateObj.format(myFormattime) + "-05:00";
        System.out.println("hora: " + formattedTime);
//        DateTimeFormatter myFormattime = DateTimeFormatter.ofPattern("hh:mm:ss");
//        String formattedTime = myDateObj.format(myFormattime) + "-05:00";
//        LocalDateTime myDateObj = LocalDateTime.now();
//        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        String formattedDate = myDateObj.format(myFormatObj);
//        DateTimeFormatter myFormattime = DateTimeFormatter.ofPattern("hh:mm:ss");
//        String formattedTime = myDateObj.format(myFormattime) + "-05:00";
        eve.setXmff1(GenEventos.Evento030(dtl.getCbc_ID(), formattedDate, formattedTime, dtl.getCbc_CompanyIDA(), dtl.getCbc_CompanyID(), "030", dtl
                .getCbc_ID(), dtl.getCbc_InvoiceTypeCode(), "96031", dtl.getCbc_RegistrationNameA(), dtl.getCbc_RegistrationName(), dtl
                .getCbc_UUID(), dtl.getCbc_CompanyID_schemeID(), dtl.getCbc_CompanyID_schemeName(), dtl.getCbc_CompanyIDEM_schemeID(), dtl
                .getCbc_CompanyIDEM_schemeName(), dtl.getFechaacuse030(), prefijoEvento));
        String archivoZIP = generarXML(eve.getXmff1(), dtl);
        System.out.println("Cufe a procesar = " + dtl.getCbc_UUID());
        InputStream inputStream = null;
        inputStream = new FileInputStream(archivoZIP);
        String zipBase64 = codificarFileEnBase64(inputStream);
        EnviarV2DIAN env = new EnviarV2DIAN();
        eventos ResulV2Envio = new eventos();
        eve = EnviarV2DIAN.EnvioFACF1(dtl.getCbc_UUID(), archivoZIP, dtl.getCbc_UUID(), zipBase64, eve);
        eve.setCufe(dtl.getCbc_UUID());
        eve.setStatus("Reportado");
        eve.setTipo("030");
        app.eventosDAO().edit(eve);
//        try {
//            comprobanteA = app.comprobanteDAO().getByCufe(dtl.getCbc_UUID());
//            comprobanteA.setStatus("2");
//            app.comprobanteDAO().edit(comprobanteA);
//        } catch (Exception e) {
//            System.out.println("Cufe con problemas = " + dtl.getCbc_UUID());
//        }
    }

    public static String codificarFileEnBase64(InputStream archivo) {
        String archivoEnBase64 = "";
        try {
            byte[] fileContent = IOUtils.toByteArray(archivo);
            archivo.read(fileContent);
            Base64.Encoder base64 = Base64.getEncoder();
            archivoEnBase64 = base64.encodeToString(fileContent);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return archivoEnBase64;
    }

    public static void UpdateBienoServicio(eventos eve, datalogs dtl, String prefijoEvento) throws ParseException, NoSuchAlgorithmException, FileNotFoundException, JSONException, Exception {
        AppFactory app = new AppFactory();
        Logs logs = new Logs();
//        comprobante comprobanteA = new comprobante();
//        datalogs DataLogs = new datalogs();
        Acuses1 GenEventos = new Acuses1();
        logs.setNit_emisor(dtl.getCbc_CompanyID());
        LocalDateTime myDateObj = LocalDateTime.ofInstant(eve.getCreatedat().toInstant(), ZoneId.of("GMT-5"));
        System.out.println("antes del formato: " + myDateObj);
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = myDateObj.format(myFormatObj);
        DateTimeFormatter myFormattime = DateTimeFormatter.ofPattern("HH:mm:ss");
        String formattedTime = myDateObj.format(myFormattime) + "-05:00";
        System.out.println("hora: " + formattedTime);
        eve.setXmff1(GenEventos.Evento032(dtl.getCbc_ID(), formattedDate, formattedTime, dtl.getCbc_CompanyIDA(), dtl.getCbc_CompanyID(), "032", dtl
                .getCbc_ID(), dtl.getCbc_InvoiceTypeCode(), "96031", dtl.getCbc_RegistrationNameA(), dtl.getCbc_RegistrationName(), dtl
                .getCbc_UUID(), dtl.getCbc_CompanyID_schemeID(), dtl.getCbc_CompanyID_schemeName(), dtl.getCbc_CompanyIDEM_schemeID(), dtl
                .getCbc_CompanyIDEM_schemeName(), eve.getCreatedat(), prefijoEvento));
        String archivoZIP = generarXML(eve.getXmff1(), dtl);
        InputStream inputStream = null;
        inputStream = new FileInputStream(archivoZIP);
        String zipBase64 = codificarFileEnBase64(inputStream);
        System.out.println("Cufe a procesar = " + dtl.getCbc_UUID());
        EnviarV2DIAN env = new EnviarV2DIAN();
        eventos ResulV2Envio = new eventos();
        eve = EnviarV2DIAN.EnvioFACF1(dtl.getCbc_UUID(), archivoZIP, dtl.getCbc_UUID(), zipBase64, eve);
        eve.setCufe(dtl.getCbc_UUID());
        eve.setStatus("Reportado");
        eve.setTipo("032");
        app.eventosDAO().edit(eve);
//        try {
//            comprobanteA = app.comprobanteDAO().getByCufe(dtl.getCbc_UUID());
//            comprobanteA.setStatus("4");
//            app.comprobanteDAO().edit(comprobanteA);
//        } catch (Exception e) {
//            System.out.println("Cufe con problemas = " + dtl.getCbc_UUID());
//        }
    }

    public static void agregaEvento(eventos eve, String tipo) throws ParseException, NoSuchAlgorithmException, FileNotFoundException, JSONException, Exception {
        AppFactory app = new AppFactory();

        eve.setCufe(eve.getCufe());
        eve.setUuid(null);
        eve.setStatus("Pendiente");
        eve.setTipo(tipo);
        eve.setXmff1(null);
        app.eventosDAO().add(eve);
    }

    public static void AceptacionServicio(eventos eve, datalogs dtl, String prefijoEvento) throws ParseException, NoSuchAlgorithmException, FileNotFoundException, JSONException, Exception {
        AppFactory app = new AppFactory();
        Logs logs = new Logs();
//        comprobante comprobanteA = new comprobante();
//        datalogs DataLogs = new datalogs();
        Acuses1 GenEventos = new Acuses1();
        logs.setNit_emisor(dtl.getCbc_CompanyID());
        LocalDateTime myDateObj = LocalDateTime.ofInstant(eve.getCreatedat().toInstant(), ZoneId.of("GMT-5"));
        System.out.println("antes del formato: " + myDateObj);
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = myDateObj.format(myFormatObj);
        DateTimeFormatter myFormattime = DateTimeFormatter.ofPattern("HH:mm:ss");
        String formattedTime = myDateObj.format(myFormattime) + "-05:00";
        System.out.println("hora: " + formattedTime);
        eve.setXmff1(GenEventos.Evento033(dtl.getCbc_ID(), formattedDate, formattedTime, dtl.getCbc_CompanyIDA(), dtl.getCbc_CompanyID(), "033", dtl
                .getCbc_ID(), dtl.getCbc_InvoiceTypeCode(), "96031", dtl.getCbc_RegistrationNameA(), dtl.getCbc_RegistrationName(), dtl
                .getCbc_UUID(), dtl.getCbc_CompanyID_schemeID(), dtl.getCbc_CompanyID_schemeName(), dtl.getCbc_CompanyIDEM_schemeID(), dtl
                .getCbc_CompanyIDEM_schemeName(), eve.getCreatedat(), prefijoEvento));
        String archivoZIP = generarXML(eve.getXmff1(), dtl);
        InputStream inputStream = null;
        inputStream = new FileInputStream(archivoZIP);
        String zipBase64 = codificarFileEnBase64(inputStream);
        EnviarV2DIAN env = new EnviarV2DIAN();
        eventos ResulV2Envio = new eventos();
        eve = EnviarV2DIAN.EnvioFACF1(dtl.getCbc_UUID(), archivoZIP, dtl.getCbc_UUID(), zipBase64, eve);
        eve.setCufe(dtl.getCbc_UUID());
        eve.setStatus("Reportado");
        eve.setTipo("033");

//        String nitReceptor = dtl.getCbc_CompanyIDA();
//        int idEmpresa = app.eventosDAO().getIdEmpresaFromRadian(nitReceptor);
//        app.comprobanteDAO().editComprobanteEmpresa(eve.getCufe(), idEmpresa);
//        if (dtl.getCbc_InvoiceTypeCode().equals("1") || dtl.getCbc_InvoiceTypeCode().equals("01")) {
//            if (eve.getStatusCode().equals("00")) {
//                eve.setEnviaPropuesta("1");
//            }
//        }
        app.eventosDAO().edit(eve);
//        try {
//            comprobanteA = app.comprobanteDAO().getByCufe(dtl.getCbc_UUID());
//            comprobanteA.setStatus("5");
//            app.comprobanteDAO().edit(comprobanteA);
//        } catch (Exception e) {
//            System.out.println("Cufe con problemas = " + dtl.getCbc_UUID());
//        }
    }

    public static void AceptacionTacita(eventos eve, datalogs dtl) throws ParseException, NoSuchAlgorithmException, FileNotFoundException, JSONException, Exception {
        AppFactory app = new AppFactory();
        Logs logs = new Logs();
        comprobante comprobanteA = new comprobante();
        datalogs DataLogs = new datalogs();
        Acuses1 GenEventos = new Acuses1();
        logs.setNit_emisor(dtl.getCbc_CompanyID());
        LocalDateTime myDateObj = LocalDateTime.ofInstant(eve.getCreatedat().toInstant(), ZoneId.of("GMT-5"));
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = myDateObj.format(myFormatObj);
        DateTimeFormatter myFormattime = DateTimeFormatter.ofPattern("hh:mm:ss");
        String formattedTime = myDateObj.format(myFormattime) + "-05:00";
        eve.setXmff1(GenEventos.Evento034(dtl.getCbc_ID(), formattedDate, formattedTime, dtl.getCbc_CompanyIDA(), dtl.getCbc_CompanyID(), "034", dtl
                .getCbc_ID(), dtl.getCbc_InvoiceTypeCode(), "96031", dtl.getCbc_RegistrationNameA(), dtl.getCbc_RegistrationName(), dtl
                .getCbc_UUID(), dtl.getCbc_CompanyID_schemeID(), dtl.getCbc_CompanyID_schemeName(), dtl.getCbc_CompanyIDEM_schemeID(), dtl
                .getCbc_CompanyIDEM_schemeName(), eve.getCreatedat()));
        String archivoZIP = generarXML(eve.getXmff1(), dtl);
        InputStream inputStream = null;
        inputStream = new FileInputStream(archivoZIP);
        String zipBase64 = codificarFileEnBase64(inputStream);
        EnviarV2DIAN env = new EnviarV2DIAN();
        eventos ResulV2Envio = new eventos();
        eve = EnviarV2DIAN.EnvioFACF1(dtl.getCbc_UUID(), archivoZIP, dtl.getCbc_UUID(), zipBase64, eve);
        eve.setCufe(dtl.getCbc_UUID());
        eve.setStatus("Reportado");
        eve.setTipo("034");
        app.eventosDAO().edit(eve);
        try {
            comprobanteA = app.comprobanteDAO().getByCufe(dtl.getCbc_UUID());
            comprobanteA.setStatus("5");
            app.comprobanteDAO().edit(comprobanteA);
        } catch (Exception e) {
            System.out.println("Cufe con problemas = " + dtl.getCbc_UUID());
        }
    }

    public void ReclamoServicio(eventos eve, datalogs dtl, String prefijoEvento) throws ParseException, NoSuchAlgorithmException, FileNotFoundException, JSONException, Exception {
        AppFactory app = new AppFactory();
        Logs logs = new Logs();
//        comprobante comprobanteA = new comprobante();
//        datalogs DataLogs = new datalogs();
        Acuses1 GenEventos = new Acuses1();
        logs.setNit_emisor(dtl.getCbc_CompanyID());
        LocalDateTime myDateObj = LocalDateTime.ofInstant(eve.getCreatedat().toInstant(), ZoneId.of("GMT-5"));
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = myDateObj.format(myFormatObj);
        DateTimeFormatter myFormattime = DateTimeFormatter.ofPattern("hh:mm:ss");
        String formattedTime = myDateObj.format(myFormattime) + "-05:00";
        System.out.println("Cufe a procesar = " + dtl.getCbc_UUID());
        eve.setXmff1(GenEventos.Evento031(dtl.getCbc_ID(), formattedDate, formattedTime, dtl.getCbc_CompanyIDA(), dtl.getCbc_CompanyID(), "031", dtl
                .getCbc_ID(), dtl.getCbc_InvoiceTypeCode(), "96031", dtl.getCbc_RegistrationNameA(), dtl.getCbc_RegistrationName(), dtl
                .getCbc_UUID(), dtl.getCbc_CompanyID_schemeID(), dtl.getCbc_CompanyID_schemeName(), dtl.getCbc_CompanyIDEM_schemeID(), dtl
                .getCbc_CompanyIDEM_schemeName(), eve.getIdCodReclamo(), eve.getCreatedat(), prefijoEvento));
        String archivoZIP = generarXML(eve.getXmff1(), dtl);
        InputStream inputStream = null;
        inputStream = new FileInputStream(archivoZIP);
        String zipBase64 = codificarFileEnBase64(inputStream);
        EnviarV2DIAN env = new EnviarV2DIAN();
        eventos ResulV2Envio = new eventos();
        eve = EnviarV2DIAN.EnvioFACF1(dtl.getCbc_UUID(), archivoZIP, dtl.getCbc_UUID(), zipBase64, eve);
        eve.setCufe(dtl.getCbc_UUID());
        eve.setStatus("Reportado");
        eve.setTipo("031");
        app.eventosDAO().edit(eve);
//        try {
//            comprobanteA = app.comprobanteDAO().getByCufe(dtl.getCbc_UUID());
//            comprobanteA.setStatus("6");
//            app.comprobanteDAO().edit(comprobanteA);
//        } catch (Exception e) {
//            System.out.println("Cufe con problemas = " + dtl.getCbc_UUID());
//        }
    }

    public static String dataToBase64(String cadea) {
        String encodedString = "";
        try {
            byte[] fileContent = cadea.getBytes("UTF8");
            encodedString = Base64.getEncoder().encodeToString(fileContent);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return encodedString;
    }

    public static String generarXML(String xmlSellado, datalogs comprobante) {
        File directorio = new File("/home/Colombia/Recepcion/" + comprobante.getCbc_CompanyIDA() + "/");
        if (!directorio.exists()) {
            if (directorio.mkdirs()) {
                System.out.println("Directorio creado");
            } else {
                System.out.println("Error al crear directorio");
            }
        }
        String NombreXML = "/home/Colombia/Recepcion/" + comprobante.getCbc_CompanyIDA() + "/" + comprobante.getCbc_CompanyID() + comprobante.getCbc_ID() + ".xml";
        String NombreZIP = NombreXML.replace(".xml", ".zip");
        File xmlFile = new File(NombreXML);
        crearXML(xmlSellado, xmlFile);
        EnviarV2DIAN env2 = new EnviarV2DIAN();
        EnviarV2DIAN.zipSingleFile(xmlFile, NombreZIP);
        return NombreZIP;
    }

    public static void crearXML(String content, File xml) {
        try {
            FileOutputStream archivoXml = new FileOutputStream(xml);
            OutputStreamWriter fileWriter = new OutputStreamWriter(archivoXml, "UTF-8");
            fileWriter.write(content);
            fileWriter.close();
        } catch (IOException ex) {
            System.out.println("Error al crear el archivo XML " + ex.getMessage());
        }
    }
}
