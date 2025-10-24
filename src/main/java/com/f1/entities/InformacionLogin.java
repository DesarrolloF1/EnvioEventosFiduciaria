/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.entities;

/**
 *
 * @author jljg
 */
public class InformacionLogin {
    int idDataForm;
    String usuario;
    String tipoPersona;
    String razonSocial;
    String correoAcuse;

    public int getIdDataForm() {
        return idDataForm;
    }

    public void setIdDataForm(int idDataForm) {
        this.idDataForm = idDataForm;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getTipoPersona() {
        return tipoPersona;
    }

    public void setTipoPersona(String tipoPersona) {
        this.tipoPersona = tipoPersona;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getCorreoAcuse() {
        return correoAcuse;
    }

    public void setCorreoAcuse(String correoAcuse) {
        this.correoAcuse = correoAcuse;
    }

    @Override
    public String toString() {
        return "InformacionLogin{" + "idDataForm=" + idDataForm + ", usuario=" + usuario + ", tipoPersona=" + tipoPersona + ", razonSocial=" + razonSocial + ", correoAcuse=" + correoAcuse + '}';
    }
    
}