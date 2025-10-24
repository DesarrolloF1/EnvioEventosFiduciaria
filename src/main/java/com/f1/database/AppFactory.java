/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.database;

import com.f1.DAO.InformacionLoginDAOImp;
import com.f1.DAO.LogsDAOImp;
import com.f1.DAO.ReceptorDAOImp;
import com.f1.DAO.comprobanteDAOImp;
import com.f1.DAO.datalogsDAOImp;
import com.f1.DAO.eventosDAOImp;

/**
 *
 * @author jljg
 */
public class AppFactory extends ConnectionSql {

    public datalogsDAOImp datalogsDAO() {
        return new datalogsDAOImp();
    }
    
     public ReceptorDAOImp receptorDAO(){
        return new ReceptorDAOImp();
    }
    
     public LogsDAOImp logsDAO(){
        return new LogsDAOImp();
    }
     
        
    public comprobanteDAOImp comprobanteDAO(){
        return new comprobanteDAOImp();
    }
    
     
    public InformacionLoginDAOImp informacionLoginDAO(){
        return new InformacionLoginDAOImp();
    }
    
     public eventosDAOImp eventosDAO(){
        return new eventosDAOImp();
    }
     
}
