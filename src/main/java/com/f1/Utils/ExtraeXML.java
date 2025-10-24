/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.f1.Utils;

import com.chilkatsoft.CkXml;
import com.f1.entities.datalogs;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 *
 * @author jljg
 */
public class ExtraeXML {

    public datalogs Extraer(String XML) {

        datalogs resp = new datalogs();
        boolean success = false;

        CkXml xml = new CkXml();
        success = xml.LoadXml(XML);
        String cbc_Description = xml.getChildContent("cac:Attachment|cac:ExternalReference|cbc:Description");

        if (cbc_Description == null) {
            cbc_Description = XML;
        } else if ("".equals(cbc_Description)) {
            cbc_Description = XML;

        }

        resp.setXML(cbc_Description);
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
        String xades_SigningTime = "";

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

        int i = 0;
        int count_i = xml.NumChildrenHavingTag("ext:UBLExtensions|ext:UBLExtension");
        while (i < count_i) {

            xml.put_I(i);

            tagPath = "ext:UBLExtensions|ext:UBLExtension[i]|ext:ExtensionContent|ds:Signature|ds:Object|xades:QualifyingProperties|xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningTime";
            if (xml.HasChildWithTag(tagPath) == true) {
                xades_SigningTime = xml.getChildContent(tagPath);
            }

            i = i + 1;
        }

        resp.setSts_QRCode(sts_QRCode);
        resp.setCbc_ID(cbc_ID);
        resp.setCbc_UUID(cbc_UUID);
        resp.setCbc_IssueDate(cbc_IssueDate);
        resp.setCbc_IssueTime(cbc_IssueTime);
        resp.setCbc_InvoiceTypeCode(cbc_InvoiceTypeCode);
        resp.setCbc_RegistrationName(cbc_RegistrationName.replace("-"," "));
        resp.setCbc_CompanyID(cbc_CompanyID);
        resp.setCbc_RegistrationNameA(cbc_RegistrationNameA.replace("-"," "));
        resp.setCbc_CompanyIDA(cbc_CompanyIDA);
        resp.setCbc_TaxExclusiveAmount(cbc_TaxExclusiveAmount);
        resp.setCbc_TaxAmount(cbc_TaxAmount);
        resp.setCbc_PayableAmount(cbc_PayableAmount);
        resp.setCbc_CompanyID_schemeID(cbc_CompanyID_schemeID);
        resp.setCbc_CompanyID_schemeName(cbc_CompanyID_schemeName);

        resp.setCbc_CompanyIDEM_schemeID(cbc_CompanyIDEM_schemeID);
        resp.setCbc_CompanyIDEM_schemeName(cbc_CompanyIDEM_schemeName);

        try {
            Timestamp timestamp = Timestamp.valueOf(xades_SigningTime.replace("T", " ").replace("-05:00", "").replace("+00:00", "").replace("Z", "").replace("+02:00", ""));
            resp.setFechaacuse030(timestamp);
        } catch (Exception e) {
            try {
                Timestamp timestamp = Timestamp.valueOf(cbc_IssueDate + " " + cbc_IssueTime.substring(0,8));
                resp.setFechaacuse030(timestamp);
            } catch (Exception ex) {
                LocalDateTime myDateObj = LocalDateTime.now();
                DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
                String formattedDate = myDateObj.format(myFormatObj);
                resp.setFechaacuse030(Timestamp.valueOf(formattedDate));
            }
        }
        return resp;
    }
}
