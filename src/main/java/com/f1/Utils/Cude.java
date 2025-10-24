/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.Utils;

import java.security.MessageDigest;
import java.util.Formatter;

/**
 *
 * @author jljg
 */
public class Cude {
    
    
     public  String getCUDE(String Num_DE, String Fec_Emi, String Hor_Emi, String NitFE, String DocAdq, String ResponseCode, String ID, 
            String DocumentTypeCode, String SoftwarePIN) {
        String cude = "";
        try {
            MessageDigest crypt = MessageDigest.getInstance("SHA-384");
            crypt.reset();
            String strToSha = Num_DE + Fec_Emi + Hor_Emi + NitFE + DocAdq + ResponseCode + ID + DocumentTypeCode + SoftwarePIN;
            // strToSha = "SETP99000000 32019-05-0608:53:36-05:00 10000.00 11900.00 04 0.00 03 0.0 11900.00 9008750 621073703227 wqeeqqew43324432234ewrewr2";

            System.out.println("str " + strToSha);
            crypt.update(strToSha.getBytes("UTF-8"));
            cude = byteToHex(crypt.digest());
        } catch (Exception e) {
            System.err.println("Ocurrio un error al generar CUFE " + e.getMessage());
        }
        return cude;
    }
     
     
    private static String byteToHex(final byte[] hash) {
        Formatter formatter = new Formatter();
        for (byte b : hash) {
            formatter.format("%02x", b);
        }
        String result = formatter.toString();
        formatter.close();
        return result;
    }
}
