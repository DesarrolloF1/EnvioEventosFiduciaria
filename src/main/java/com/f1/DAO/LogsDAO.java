/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.DAO;

import com.f1.entities.Logs;
import java.util.List;

/**
 *
 * @author jljg
 */

public interface LogsDAO extends DAO<Logs, Integer>{
    public List<Logs> getAllPends();
}
