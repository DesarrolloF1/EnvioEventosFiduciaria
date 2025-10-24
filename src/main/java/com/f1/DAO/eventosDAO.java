/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.DAO;

import com.f1.entities.Receptor;
import com.f1.entities.eventos;

/**
 *
 * @author jljg
 */
public interface eventosDAO extends DAO<eventos, Integer>{
    public eventos getevento(String uuid);
}
