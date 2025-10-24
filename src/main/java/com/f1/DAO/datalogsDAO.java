/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.f1.DAO;

import com.f1.entities.datalogs;
import java.util.List;

/**
 *
 * @author jljg
 */
public interface datalogsDAO extends DAO<datalogs, Integer> {

    public List<datalogs> getAllPends();
}

    
