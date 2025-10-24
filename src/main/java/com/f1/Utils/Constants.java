/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.Utils;

/**
 *
 * @author jljg
 */
public class Constants {

     public static String DB_ALIAS = "WfRecepcionCoFiduciariaDaviviendaProd.dbo.";//qa
    public static String DATABASE = "WfRecepcionCoFiduciariaDaviviendaProd";//qa
    public static String DATABASE_RADIAN = "RadianDavivienda";//qa
    
//    public static String DATABASE_RADIAN = "RadianDaviviendaProd";//qa
//    public static String DB_ALIAS = "WfRecepcionCoDaviviendaProd.dbo.";//prod
//    public static String DATABASE = "WfRecepcionCoDaviviendaProd";//prod

    public static String DB_USER = "sa";
    public static String DB_PASSWORD = "F4ctur41$4$Col";
    public static String DB_DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver";

    public static String DB_URL = "jdbc:sqlserver://100.0.0.45:1433;databaseName=" + DATABASE;//prod
//    public static String DB_URL = "jdbc:sqlserver://10.0.0.220:1433;databaseName=" + DATABASE;//qa
    
//    public static String DB_URL_Radian = "jdbc:sqlserver://100.0.0.45:1433;databaseName=" + DATABASE_RADIAN;//prod
    public static String DB_URL_Radian = "jdbc:sqlserver://10.0.0.220:1433;databaseName=" + DATABASE_RADIAN;//qa

    //public static String RUTA_ZIP = "/opt/Recepcion/ZIP/";
    public static String RUTA_ZIP = "/home/Recepcion/ZIP/";
//    public static String RUTA_ZIP = "C://home//Recepcion//ZIP//";

}
