/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.Utils;

import com.chilkatsoft.CkBinData;
import com.chilkatsoft.CkGlobal;
import com.chilkatsoft.CkXml;
import com.chilkatsoft.CkZip;
import com.chilkatsoft.CkZipEntry;
import com.f1.database.AppFactory;
import com.f1.entities.datalogs;
import java.util.List;

/**
 *
 * @author jljg
 */
public class GeneraZIP {
    
    public static void main(String[] args) {
        String dataZip = "";
        CkGlobal glob = new CkGlobal();
        boolean success2 = glob.UnlockBundle("FACTUR.CBX092020_9hYxLW6558AT");
        CkBinData zipData = new CkBinData();
                boolean success = zipData.AppendEncoded("", "base64");
                success = zipData.WriteFile(Constants.RUTA_ZIP + "test" + ".zip");
    }

    public List<datalogs> Genera(List<datalogs> DataLogs) {

        CkGlobal glob = new CkGlobal();
        boolean success2 = glob.UnlockBundle("FACTUR.CBX092020_9hYxLW6558AT");
        if (success2 != true) {
            System.out.println(glob.lastErrorText());
            return null;
        }

        if (!DataLogs.isEmpty()) {
            for (datalogs logs : DataLogs) {

                CkBinData zipData = new CkBinData();
                boolean success = zipData.AppendEncoded(logs.getZip(), "base64");
                success = zipData.WriteFile(Constants.RUTA_ZIP + logs.getUUID() + ".zip");
                if (success != true) {
                    System.out.println("failed to write Zip file.");
                    logs.setRuta("Error");
                    logs.setCantidad(0);
                    logs.setResultado("Archivo no es un ZIP");
                } else {
                    logs.setRuta(Constants.RUTA_ZIP + logs.getUUID() + ".zip");
                    //calcula los archivos
                    CkZip zip = new CkZip();

                    success = zip.OpenZip(logs.getRuta());
                    if (success != true) {
                        System.out.println(zip.lastErrorText());
                        logs.setCantidad(0);
                        logs.setResultado("Archivo no contiene documentos");
                    } else {

                        int n;
                        n = zip.get_NumEntries();
                        logs.setCantidad(n);
                        if (n > 2) {
                            logs.setResultado("Archivo con mas de un documentos");
                        } else {

                            CkZipEntry entry = zip.FirstMatchingEntry("*.xml");
                            if (zip.get_LastMethodSuccess() != true) {
                                System.out.println("Archivo sin  docuemntos xml");
                                logs.setResultado("Archivo no contiene documentos xml");
                            } else {
                                CkZipEntry nextEntry;
                                String pemStr;

                                boolean bContinue = true;
                                while ((bContinue == true)) {

                                    System.out.println("Entry: " + entry.fileName());

                                    logs.setNomArchivo(entry.fileName());

                                    // Get the uncommpressed contents of the entry:
                                    pemStr = entry.unzipToString(0, "utf-8");
                                    logs.setAD(pemStr);
                                    ///System.out.println(pemStr);

                                    nextEntry = entry.NextMatchingEntry("*.xml");
                                    bContinue = entry.get_LastMethodSuccess();

                                    entry = nextEntry;

                                    CkXml xml = new CkXml();
                                    success = xml.LoadXml(pemStr);
                                    String cbc_Description = xml.getChildContent("cac:Attachment|cac:ExternalReference|cbc:Description");

                                    if (cbc_Description != null) {

                                        if ("".equals(cbc_Description)) {
                                            logs.setResultado("Archivo no contiene documentos xml Valido");
                                        } else {
                                            logs.setXML(cbc_Description);
                                            CkXml xml2 = new CkXml();
                                            success = xml.LoadXml(cbc_Description);

                                            String tagPath;
                                            String sts_QRCode = "";
                                            String cbc_ID = "";
                                            String cbc_UUID = "";
                                            String cbc_IssueDate = "";
                                            String cbc_IssueTime = "";
                                            String cbc_InvoiceTypeCode = "";
                                            String cbc_RegistrationName = "";
                                            String cbc_CompanyID = "";
                                            String cbc_RegistrationNameA = "";
                                            String cbc_CompanyIDA = "";
                                            String cbc_TaxExclusiveAmount = "";
                                            String cbc_TaxAmount = "";
                                            String cbc_PayableAmount = "";
                                            String cbc_CompanyID_schemeID = "";
                                            String cbc_CompanyID_schemeName = "";
                                            String cbc_CompanyIDEM_schemeID = "";
                                            String cbc_CompanyIDEM_schemeName = "";

                                            tagPath = "ext:UBLExtensions|ext:UBLExtension[i]|ext:ExtensionContent|sts:DianExtensions|sts:QRCode";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                sts_QRCode = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cbc:ID";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_ID = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cbc:UUID";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_UUID = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cbc:IssueDate";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_IssueDate = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cbc:IssueTime";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_IssueTime = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cbc:InvoiceTypeCode";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_InvoiceTypeCode = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cac:AccountingSupplierParty|cac:Party|cac:PartyTaxScheme|cbc:RegistrationName";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_RegistrationName = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cac:AccountingSupplierParty|cac:Party|cac:PartyTaxScheme|cbc:CompanyID";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_CompanyID = xml.getChildContent(tagPath);
                                                cbc_CompanyIDEM_schemeID = xml.chilkatPath("cac:AccountingSupplierParty|cac:Party|cac:PartyTaxScheme|cbc:CompanyID|(schemeID)");
                                                cbc_CompanyIDEM_schemeName = xml.chilkatPath("cac:AccountingSupplierParty|cac:Party|cac:PartyTaxScheme|cbc:CompanyID|(schemeName)");

                                            }

                                            tagPath = "cac:AccountingCustomerParty|cac:Party|cac:PartyTaxScheme|cbc:RegistrationName";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_RegistrationNameA = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cac:AccountingCustomerParty|cac:Party|cac:PartyTaxScheme|cbc:CompanyID";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_CompanyIDA = xml.getChildContent(tagPath);

                                                cbc_CompanyID_schemeID = xml.chilkatPath("cac:AccountingCustomerParty|cac:Party|cac:PartyTaxScheme|cbc:CompanyID|(schemeID)");
                                                cbc_CompanyID_schemeName = xml.chilkatPath("cac:AccountingCustomerParty|cac:Party|cac:PartyTaxScheme|cbc:CompanyID|(schemeName)");
                                            }

                                            tagPath = "cac:LegalMonetaryTotal|cbc:TaxExclusiveAmount";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_TaxExclusiveAmount = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cac:TaxTotal|cbc:TaxAmount";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_TaxAmount = xml.getChildContent(tagPath);
                                            }

                                            tagPath = "cac:LegalMonetaryTotal|cbc:PayableAmount";
                                            if (xml.HasChildWithTag(tagPath) == true) {
                                                cbc_PayableAmount = xml.getChildContent(tagPath);
                                            }

                                            logs.setSts_QRCode(sts_QRCode);
                                            logs.setCbc_ID(cbc_ID);
                                            logs.setCbc_UUID(cbc_UUID);
                                            logs.setCbc_IssueDate(cbc_IssueDate);
                                            logs.setCbc_IssueTime(cbc_IssueTime);
                                            logs.setCbc_InvoiceTypeCode(cbc_InvoiceTypeCode);
                                            logs.setCbc_RegistrationName(cbc_RegistrationName);
                                            logs.setCbc_CompanyID(cbc_CompanyID);
                                            logs.setCbc_RegistrationNameA(cbc_RegistrationNameA);
                                            logs.setCbc_CompanyIDA(cbc_CompanyIDA);
                                            logs.setCbc_TaxExclusiveAmount(cbc_TaxExclusiveAmount);
                                            logs.setCbc_TaxAmount(cbc_TaxAmount);
                                            logs.setCbc_PayableAmount(cbc_PayableAmount);
                                            logs.setCbc_CompanyID_schemeID(cbc_CompanyID_schemeID);
                                            logs.setCbc_CompanyID_schemeName(cbc_CompanyID_schemeName);

                                            logs.setCbc_CompanyIDEM_schemeID(cbc_CompanyIDEM_schemeID);
                                            logs.setCbc_CompanyIDEM_schemeName(cbc_CompanyIDEM_schemeName);
                                            
                                            AppFactory app = new AppFactory();
//                                            app.datalogsDAO().edit2(logs);
                                            

                                        }
                                    } else {
                                        logs.setResultado("Archivo no contiene documentos xml Valido");
                                    }
                                }
                            }
                        }
                    }
                }

            }
        }
        return DataLogs;
    }
}
