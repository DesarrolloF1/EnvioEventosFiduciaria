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
import java.util.Date;
import org.joda.time.DateTime;

public class eventos {

    Integer id;
    String tipo;
    String uuid;
    String status;
    String xmff1;
    String dian;
    Timestamp created_at;
    String cufe;
    String DianDesc;
    String StatusCode = "";
    String Descripcion = "";
    String Mensaje = "";
    String Valido = "";
    String Xml = "";
    String XmlDocumentKey = "";
    String idCodReclamo = "";
    String enviaPropuesta = "";
    Date createdat;

    public Date getCreatedat() {
        return createdat;
    }

    public void setCreatedat(Date createdat) {
        this.createdat = createdat;
    }

    public String getIdCodReclamo() {
        return idCodReclamo;
    }

    public void setIdCodReclamo(String idCodReclamo) {
        this.idCodReclamo = idCodReclamo;
    }

    public String getStatusCode() {
        return StatusCode;
    }

    public void setStatusCode(String StatusCode) {
        this.StatusCode = StatusCode;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public String getMensaje() {
        return Mensaje;
    }

    public void setMensaje(String Mensaje) {
        this.Mensaje = Mensaje;
    }

    public String getValido() {
        return Valido;
    }

    public void setValido(String Valido) {
        this.Valido = Valido;
    }

    public String getXml() {
        return Xml;
    }

    public void setXml(String Xml) {
        this.Xml = Xml;
    }

    public String getXmlDocumentKey() {
        return XmlDocumentKey;
    }

    public void setXmlDocumentKey(String XmlDocumentKey) {
        this.XmlDocumentKey = XmlDocumentKey;
    }

    public String getDianDesc() {
        return DianDesc;
    }

    public void setDianDesc(String DianDesc) {
        this.DianDesc = DianDesc;
    }

    public String getDian() {
        return dian;
    }

    public void setDian(String dian) {
        this.dian = dian;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getXmff1() {
        return xmff1;
    }

    public void setXmff1(String xmff1) {
        this.xmff1 = xmff1;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }

    public String getCufe() {
        return cufe;
    }

    public void setCufe(String cufe) {
        this.cufe = cufe;
    }

    public void setEnviaPropuesta(String enviaPropuesta) {
        this.enviaPropuesta = enviaPropuesta;
    }

    public String getEnviaPropuesta() {
        return enviaPropuesta;
    }

}
