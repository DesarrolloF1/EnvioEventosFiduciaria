/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.f1.DAO;

import com.f1.entities.comprobante;

import java.util.List;

/**
 *
 * @author jljg
 */
public interface comprobanteDAO extends DAO<comprobante, Integer> {

    public comprobante getByCufe(String cufe);
}
