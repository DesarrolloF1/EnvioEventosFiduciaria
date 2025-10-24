/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.entities;

/**
 *
 * @author jljg
 */

import java.io.Serializable;
import java.sql.Timestamp;
import org.joda.time.DateTime;

public class comprobante {

    
    Integer id;
    String identificador;
    String cufe;
    DateTime fechaEmision;
    String horaEmision;
    Timestamp fechaEnvio, fechaAutorizacion;
    String tipoComprobante;
    String moneda;
    String tipoEmisor;
    String nitEmisor;
    String nombreEmisor;
    String tipoRegimen;
    String nitReceptor;
    String nombreReceptor;
    double subtotal;
    double impuesto;
    double total;
    String status;
    String error;
    String usuario;
    String mailResponse;
    String servicio;
    String autorizada;
    String comentariosReceptor;
    String mailStatus;
    String xmlB64;
    String pdfB64;
    String zipB64;
    String facturaAAnular;
    Integer idValCorreos;
    String version;
    int log_id;
    String trm;
    double ImpuestoComprobante;
    String nitmandatario;
    int dvmandatario;
    String gestionador;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getCufe() {
        return cufe;
    }

    public void setCufe(String cufe) {
        this.cufe = cufe;
    }

    public DateTime getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(DateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getHoraEmision() {
        return horaEmision;
    }

    public void setHoraEmision(String horaEmision) {
        this.horaEmision = horaEmision;
    }

    public Timestamp getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Timestamp fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public Timestamp getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Timestamp fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(String tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public String getTipoEmisor() {
        return tipoEmisor;
    }

    public void setTipoEmisor(String tipoEmisor) {
        this.tipoEmisor = tipoEmisor;
    }

    public String getNitEmisor() {
        return nitEmisor;
    }

    public void setNitEmisor(String nitEmisor) {
        this.nitEmisor = nitEmisor;
    }

    public String getNombreEmisor() {
        return nombreEmisor;
    }

    public void setNombreEmisor(String nombreEmisor) {
        this.nombreEmisor = nombreEmisor;
    }

    public String getTipoRegimen() {
        return tipoRegimen;
    }

    public void setTipoRegimen(String tipoRegimen) {
        this.tipoRegimen = tipoRegimen;
    }

    public String getNitReceptor() {
        return nitReceptor;
    }

    public void setNitReceptor(String nitReceptor) {
        this.nitReceptor = nitReceptor;
    }

    public String getNombreReceptor() {
        return nombreReceptor;
    }

    public void setNombreReceptor(String nombreReceptor) {
        this.nombreReceptor = nombreReceptor;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getMailResponse() {
        return mailResponse;
    }

    public void setMailResponse(String mailResponse) {
        this.mailResponse = mailResponse;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public String getAutorizada() {
        return autorizada;
    }

    public void setAutorizada(String autorizada) {
        this.autorizada = autorizada;
    }

    public String getComentariosReceptor() {
        return comentariosReceptor;
    }

    public void setComentariosReceptor(String comentariosReceptor) {
        this.comentariosReceptor = comentariosReceptor;
    }

    public String getMailStatus() {
        return mailStatus;
    }

    public void setMailStatus(String mailStatus) {
        this.mailStatus = mailStatus;
    }

    public String getXmlB64() {
        return xmlB64;
    }

    public void setXmlB64(String xmlB64) {
        this.xmlB64 = xmlB64;
    }

    public String getPdfB64() {
        return pdfB64;
    }

    public void setPdfB64(String pdfB64) {
        this.pdfB64 = pdfB64;
    }

    public String getZipB64() {
        return zipB64;
    }

    public void setZipB64(String zipB64) {
        this.zipB64 = zipB64;
    }

    public String getFacturaAAnular() {
        return facturaAAnular;
    }

    public void setFacturaAAnular(String facturaAAnular) {
        this.facturaAAnular = facturaAAnular;
    }

    public Integer getIdValCorreos() {
        return idValCorreos;
    }

    public void setIdValCorreos(Integer idValCorreos) {
        this.idValCorreos = idValCorreos;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public int getLog_id() {
        return log_id;
    }

    public void setLog_id(int log_id) {
        this.log_id = log_id;
    }

    public String getTrm() {
        return trm;
    }

    public void setTrm(String trm) {
        this.trm = trm;
    }

    public double getImpuestoComprobante() {
        return ImpuestoComprobante;
    }

    public void setImpuestoComprobante(double ImpuestoComprobante) {
        this.ImpuestoComprobante = ImpuestoComprobante;
    }

    public String getNitmandatario() {
        return nitmandatario;
    }

    public void setNitmandatario(String nitmandatario) {
        this.nitmandatario = nitmandatario;
    }

    public int getDvmandatario() {
        return dvmandatario;
    }

    public void setDvmandatario(int dvmandatario) {
        this.dvmandatario = dvmandatario;
    }

    public String getGestionador() {
        return gestionador;
    }

    public void setGestionador(String gestionador) {
        this.gestionador = gestionador;
    }
    
    

}
