/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.DAO;

import com.f1.entities.InformacionLogin;

/**
 *
 * @author jljg
 */
public interface InformacionLoginDAO extends DAO<InformacionLogin, Integer> {

    public InformacionLogin getByNumeroDocumento(String nitReceptor);

}
