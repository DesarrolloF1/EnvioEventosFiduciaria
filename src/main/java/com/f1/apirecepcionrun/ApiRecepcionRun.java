package com.f1.apirecepcionrun;

import com.f1.Utils.CreaComprobante;
import com.f1.Utils.ExtraeXML;
import com.f1.Utils.GeneraZIP;
import com.f1.database.AppFactory;
import com.f1.entities.datalogs;
import com.f1.entities.eventos;
import java.util.ArrayList;
import java.util.List;

public class ApiRecepcionRun {

    static AppFactory app;

    static {
        try {
//            System.load("/home/Chilkat/Java/libchilkat.so");
            System.load("C:\\chilkatJava\\chilkat-9.5.0-jdk8-x64\\chilkat.dll");
        } catch (UnsatisfiedLinkError e) {
            System.err.println("Native code library failed to load.\n" + e);
            System.exit(1);
        }
    }

    public static void main(String[] args) throws Exception {
        app = new AppFactory();
        getAllDocument();
    }

    public static void getAllDocument() throws Exception {
        List<eventos> ListEventos = new ArrayList<>();
        ListEventos = app.eventosDAO().getAll();

        if (!ListEventos.isEmpty()) {
            processDocument2(ListEventos);
        } else {
            System.out.println("No existen eventos pendientes por procesar");
        }

        ListEventos = new ArrayList<>();
        ListEventos = app.eventosDAO().getEv20xEv30();

        if (!ListEventos.isEmpty()) {
            processDocumentEvnt32x33(ListEventos);
        } else {
            System.out.println("No existen eventos nuevos por generar");
        }

    }

    public static void processDocument(List<datalogs> DataLogs) throws Exception {
        GeneraZIP GenZip = new GeneraZIP();
        CreaComprobante cre = new CreaComprobante();
        List<datalogs> ArregloDoc = GenZip.Genera(DataLogs);
        if (ArregloDoc.size() > 0) {
            String prefijo030 = "ARCA";
            prefijo030 = app.eventosDAO().getPrefijoEvento("030");
            for (datalogs logs : ArregloDoc) {
                System.out.println("UUID : " + logs.getUUID());
                CreaComprobante.addComproban(logs, prefijo030);
            }
        } else {
            System.out.println("No existen documentos pendientes por procesar");
        }
    }

    public static void processDocumentEvnt32x33(List<eventos> Eventos) throws Exception {
        int o = 1;
        if (Eventos.size() > 0) {
            for (eventos logs : Eventos) {
                System.out.println("Registro " + o + " de " + Eventos.size() + " " + logs.getCufe());
                CreaComprobante.agregaEvento(logs, "032");
                CreaComprobante.agregaEvento(logs, "033");
                o++;
            }
        } else {
            System.out.println("No existen documentos pendientes por procesar");
        }
    }

    public static void processDocument2(List<eventos> Eventos) throws Exception {
        CreaComprobante cre = new CreaComprobante();
        ExtraeXML extra = new ExtraeXML();
        int o = 1;
        String prefijo030 = "ARCA";
        String prefijo031 = "RECA";
        String prefijo032 = "RBCA";
        String prefijo033 = "ACCA";
        if (Eventos.size() > 0) {
            prefijo030 = app.eventosDAO().getPrefijoEvento("030");
            prefijo031 = app.eventosDAO().getPrefijoEvento("031");
            prefijo032 = app.eventosDAO().getPrefijoEvento("032");
            prefijo033 = app.eventosDAO().getPrefijoEvento("033");
            for (eventos logs : Eventos) {
                logs.setXmff1(app.eventosDAO().geteventoUUID(logs.getUuid(), logs.getCufe()));
                System.out.println("Registro " + o + " de " + Eventos.size());
                if (logs.getXmff1() != null && !"".contains(logs.getXmff1())) {
                    datalogs dtl = extra.Extraer(logs.getXmff1());
                    if ("030".equals(logs.getTipo())) {
                        CreaComprobante.UpdateAcuse(logs, dtl, prefijo030);
                    } else if ("032".equals(logs.getTipo())) {
                        if (validaEventoPrevio(logs.getCufe(), "030")) {
                            CreaComprobante.UpdateBienoServicio(logs, dtl, prefijo032);
                        } else {
                            System.out.println("No existe un evento previo, no procesara");
                        }
                    } else if ("033".equals(logs.getTipo())) {
                        if (validaEventoPrevio(logs.getCufe(), "032")) {
                            CreaComprobante.AceptacionServicio(logs, dtl, prefijo033);
                        } else {
                            System.out.println("No existe un evento previo, no procesara");
                        }
                    } else if ("031".equals(logs.getTipo())) {
                        if (validaEventoPrevio(logs.getCufe(), "032")) {
                            cre.ReclamoServicio(logs, dtl, prefijo031);
                        } else {
                            System.out.println("No existe un evento previo, no procesara");
                        }
                    }
                } else {
                    app.eventosDAO().edit3(logs);
                }
                o++;
//                break;
            }
        } else {
            System.out.println("No existen documentos pendientes por procesar");
        }
    }

    public static boolean validaEventoPrevio(String cufe, String tipo) {
        boolean existe = false;
        try {
            System.out.println("Valida existencia de envio de evento previo " + tipo + " CUFE " + cufe);
            eventos ev = app.eventosDAO().geteventoByCufeTipo(cufe, tipo);
            if (ev != null && ev.getStatus() != null && !ev.getStatus().equals("")) {
                existe = true;
            }
        } catch (Exception e) {
            System.out.println("Ocurrio un error al validar evento previo " + e.getMessage());
        }
        return existe;
    }
}
