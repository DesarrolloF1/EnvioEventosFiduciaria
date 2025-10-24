/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.entities;

import java.sql.Timestamp;
import java.io.Serializable;

/**
 *
 * @author jljg
 */
public class Logs implements Serializable {

    private static final long serialVersion = 1L;

    int id;
    String origen;
    String subject;
    String xml;
    String pdf;
    String anexos;
    int status_id;
    Timestamp executed_at, created_at;
    String note;
    String nit_emisor;
    String correoLectura;
    int idCorreo;
    String correoorigen;
    String UUIDd;

    public String getUUIDd() {
        return UUIDd;
    }

    public void setUUIDd(String UUIDd) {
        this.UUIDd = UUIDd;
    }
    
    

    public Logs() {
    }

    public String getCorreoorigen() {
        return correoorigen;
    }

    public void setCorreoorigen(String correoorigen) {
        this.correoorigen = correoorigen;
    }

    public String getCorreoLectura() {
        return correoLectura;
    }

    public void setCorreoLectura(String correoLectura) {
        this.correoLectura = correoLectura;
    }

    public int getIdCorreo() {
        return idCorreo;
    }

    public void setIdCorreo(int idCorreo) {
        this.idCorreo = idCorreo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }

    public String getPdf() {
        return pdf;
    }

    public void setPdf(String pdf) {
        this.pdf = pdf;
    }

    public String getAnexos() {
        return anexos;
    }

    public void setAnexos(String anexos) {
        this.anexos = anexos;
    }

    public int getStatus_id() {
        return status_id;
    }

    public void setStatus_id(int status_id) {
        this.status_id = status_id;
    }

    public Timestamp getExecuted_at() {
        return executed_at;
    }

    public void setExecuted_at(Timestamp executed_at) {
        this.executed_at = executed_at;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getNit_emisor() {
        return nit_emisor;
    }

    public void setNit_emisor(String nit_emisor) {
        this.nit_emisor = nit_emisor;
    }

    @Override
    public String toString() {
        return "Logs{" + "id=" + id + ", origen=" + origen + ", subject=" + subject + ", xml=" + xml + ", pdf=" + pdf
                + ", anexos=" + anexos + ", status_id=" + status_id + ", executed_at=" + executed_at + ", created_at=" + created_at
                + ", note=" + note + ", nit_emisor=" + nit_emisor + '}';
    }

}
