/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.Utils;

import com.chilkatsoft.CkCert;
import com.chilkatsoft.CkStringBuilder;
import com.chilkatsoft.CkXml;
import com.chilkatsoft.CkXmlDSig;
import com.chilkatsoft.CkXmlDSigGen;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;

/**
 *
 * @author jljg
 */
public class Acuses {

    //prod
    //public static String qrlink = "https://catalogo-vpfe.dian.gov.co/document/searchqr?documentkey=";
    //Prue
    public static String qrlink = "https://catalogo-vpfe-hab.dian.gov.co/document/searchqr?documentkey=";

    public String Evento030(String Num_DE, String Fec_Emi, String Hor_Emi, String NitFE, String DocAdq, String ResponseCode, String ID,
            String DocumentTypeCode, String SoftwarePIN, String NomEmisor, String NomReceptor, String CufeDoc) throws NoSuchAlgorithmException {

        Cude genCude = new Cude();

        String Resultado = "";
        String idAP = (Num_DE);

        boolean success = true;
        // Create the XML to be signed...
        CkXml xmlToSign = new CkXml();
        xmlToSign.put_Tag("ApplicationResponse");
        xmlToSign.AddAttribute("xmlns", "urn:oasis:names:specification:ubl:schema:xsd:ApplicationResponse-2");
        xmlToSign.AddAttribute("xmlns:cac", "urn:oasis:names:specification:ubl:schema:xsd:CommonAggregateComponents-2");
        xmlToSign.AddAttribute("xmlns:cbc", "urn:oasis:names:specification:ubl:schema:xsd:CommonBasicComponents-2");
        xmlToSign.AddAttribute("xmlns:ds", "http://www.w3.org/2000/09/xmldsig#");
        xmlToSign.AddAttribute("xmlns:ext", "urn:oasis:names:specification:ubl:schema:xsd:CommonExtensionComponents-2");
        xmlToSign.AddAttribute("xmlns:sts", "dian:gov:co:facturaelectronica:Structures-2-1");
        xmlToSign.AddAttribute("xmlns:xades", "http://uri.etsi.org/01903/v1.3.2#");
        xmlToSign.AddAttribute("xmlns:xades141", "http://uri.etsi.org/01903/v1.4.1#");
        xmlToSign.AddAttribute("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
        xmlToSign.AddAttribute("xsi:schemaLocation", "urn:oasis:names:specification:ubl:schema:xsd:ApplicationResponse-2 http://docs.oasis-open.org/ubl/os-UBL-2.1/xsd/maindoc/UBL-ApplicationResponse-2.1.xsd");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:InvoiceSource|cbc:IdentificationCode", true, "listAgencyID", "6");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:InvoiceSource|cbc:IdentificationCode", true, "listAgencyName", "United Nations Economic Commission for Europe");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:InvoiceSource|cbc:IdentificationCode", true, "listSchemeURI", "urn:oasis:names:specification:ubl:codelist:gc:CountryIdentificationCode-2.1");
        xmlToSign.UpdateChildContent("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:InvoiceSource|cbc:IdentificationCode", "CO");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareProvider|sts:ProviderID", true, "schemeID", "6");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareProvider|sts:ProviderID", true, "schemeName", "31");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareProvider|sts:ProviderID", true, "schemeAgencyID", "195");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareProvider|sts:ProviderID", true, "schemeAgencyName", "CO, DIAN (Dirección de Impuestos y Aduanas Nacionales)");
        xmlToSign.UpdateChildContent("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareProvider|sts:ProviderID", "900875062");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareProvider|sts:SoftwareID", true, "schemeAgencyID", "195");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareProvider|sts:SoftwareID", true, "schemeAgencyName", "CO, DIAN (Dirección de Impuestos y Aduanas Nacionales)");
        xmlToSign.UpdateChildContent("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareProvider|sts:SoftwareID", "f8ac8eec-8dda-4cef-a18e-0943bd50161b");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareSecurityCode", true, "schemeAgencyID", "195");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareSecurityCode", true, "schemeAgencyName", "CO, DIAN (Dirección de Impuestos y Aduanas Nacionales)");
        xmlToSign.UpdateChildContent("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:SoftwareSecurityCode", toSHA384("f8ac8eec-8dda-4cef-a18e-0943bd50161b", "96031", idAP));
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:AuthorizationProvider|sts:AuthorizationProviderID", true, "schemeID", "4");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:AuthorizationProvider|sts:AuthorizationProviderID", true, "schemeName", "31");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:AuthorizationProvider|sts:AuthorizationProviderID", true, "schemeAgencyID", "195");
        xmlToSign.UpdateAttrAt("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:AuthorizationProvider|sts:AuthorizationProviderID", true, "schemeAgencyName", "CO, DIAN (Dirección de Impuestos y Aduanas Nacionales)");
        xmlToSign.UpdateChildContent("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:AuthorizationProvider|sts:AuthorizationProviderID", "800197268");
        xmlToSign.UpdateChildContent("ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent|sts:DianExtensions|sts:QRCode", qrlink + CufeDoc);
        xmlToSign.UpdateChildContent("ext:UBLExtensions|ext:UBLExtension[1]|ext:ExtensionContent", "");
        xmlToSign.UpdateChildContent("cbc:UBLVersionID", "UBL 2.1");
        xmlToSign.UpdateChildContent("cbc:CustomizationID", "1");
        xmlToSign.UpdateChildContent("cbc:ProfileID", "DIAN 2.1: ApplicationResponse de la Factura Electrónica de Venta");
        xmlToSign.UpdateChildContent("cbc:ProfileExecutionID", "2");
        xmlToSign.UpdateChildContent("cbc:ID", idAP);
        xmlToSign.UpdateAttrAt("cbc:UUID", true, "schemeID", "2");
        xmlToSign.UpdateAttrAt("cbc:UUID", true, "schemeName", "CUDE-SHA384");
        xmlToSign.UpdateChildContent("cbc:UUID", genCude.getCUDE(Num_DE, Fec_Emi, Hor_Emi, NitFE, DocAdq, ResponseCode, ID, DocumentTypeCode, SoftwarePIN));
        xmlToSign.UpdateChildContent("cbc:IssueDate", Fec_Emi);
        xmlToSign.UpdateChildContent("cbc:IssueTime", Hor_Emi);
        xmlToSign.UpdateChildContent("cbc:Note", "ACR00212020-12-1218:30:37-05:00900373987900373981030SETG9800003580120191");
        xmlToSign.UpdateChildContent("cbc:Note[1]", "fa326ca7-c1f8-40d3-a6fc-24d7c104060720191ACR0021");
        xmlToSign.UpdateChildContent("cac:SenderParty|cac:PartyTaxScheme|cbc:RegistrationName", NomEmisor);
        xmlToSign.UpdateAttrAt("cac:SenderParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeAgencyID", "195");
        xmlToSign.UpdateAttrAt("cac:SenderParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeAgencyName", "CO, DIAN (Dirección de Impuestos y Aduanas Nacionales)");
        xmlToSign.UpdateAttrAt("cac:SenderParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeID", "1");
        xmlToSign.UpdateAttrAt("cac:SenderParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeName", "31");
        xmlToSign.UpdateAttrAt("cac:SenderParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeVersionID", "1");
        xmlToSign.UpdateChildContent("cac:SenderParty|cac:PartyTaxScheme|cbc:CompanyID", NitFE);
        xmlToSign.UpdateChildContent("cac:SenderParty|cac:PartyTaxScheme|cac:TaxScheme|cbc:ID", "01");
        xmlToSign.UpdateChildContent("cac:SenderParty|cac:PartyTaxScheme|cac:TaxScheme|cbc:Name", "IVA");
        xmlToSign.UpdateChildContent("cac:ReceiverParty|cac:PartyTaxScheme|cbc:RegistrationName", NomReceptor);
        xmlToSign.UpdateAttrAt("cac:ReceiverParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeAgencyID", "195");
        xmlToSign.UpdateAttrAt("cac:ReceiverParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeAgencyName", "CO, DIAN (Dirección de Impuestos y Aduanas Nacionales)");
        xmlToSign.UpdateAttrAt("cac:ReceiverParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeID", "1");
        xmlToSign.UpdateAttrAt("cac:ReceiverParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeName", "31");
        xmlToSign.UpdateAttrAt("cac:ReceiverParty|cac:PartyTaxScheme|cbc:CompanyID", true, "schemeVersionID", "1");
        xmlToSign.UpdateChildContent("cac:ReceiverParty|cac:PartyTaxScheme|cbc:CompanyID", DocAdq);
        xmlToSign.UpdateChildContent("cac:ReceiverParty|cac:PartyTaxScheme|cac:TaxScheme|cbc:ID", "01");
        xmlToSign.UpdateChildContent("cac:ReceiverParty|cac:PartyTaxScheme|cac:TaxScheme|cbc:Name", "IVA");
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:Response|cbc:ResponseCode", ResponseCode);
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:Response|cbc:Description", "Acuse de recibo de Factura Electrónica de Venta");
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:DocumentReference|cbc:ID", ID);
        xmlToSign.UpdateAttrAt("cac:DocumentResponse|cac:DocumentReference|cbc:UUID", true, "schemeName", "CUFE-SHA384");
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:DocumentReference|cbc:UUID", CufeDoc);
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:DocumentReference|cbc:DocumentTypeCode", "01");
        xmlToSign.UpdateAttrAt("cac:DocumentResponse|cac:IssuerParty|cac:Person|cbc:ID", true, "schemeID", "3");
        xmlToSign.UpdateAttrAt("cac:DocumentResponse|cac:IssuerParty|cac:Person|cbc:ID", true, "schemeName", "13");
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:IssuerParty|cac:Person|cbc:ID", "1018465675");
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:IssuerParty|cac:Person|cbc:FirstName", "LAYNE");
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:IssuerParty|cac:Person|cbc:FamilyName", "SILVA");
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:IssuerParty|cac:Person|cbc:JobTitle", "Revisor Fiscal");
        xmlToSign.UpdateChildContent("cac:DocumentResponse|cac:IssuerParty|cac:Person|cbc:OrganizationDepartment", "Juridica");

        CkXmlDSigGen gen = new CkXmlDSigGen();

        gen.put_SigLocation("ApplicationResponse|ext:UBLExtensions|ext:UBLExtension|ext:ExtensionContent");
        gen.put_SigLocationMod(0);
        gen.put_SigId("xmldsig-c29b55c3-1419-4834-8e58-3c663bee780b");
        gen.put_SigNamespacePrefix("ds");
        gen.put_SigNamespaceUri("http://www.w3.org/2000/09/xmldsig#");
        gen.put_SigValueId("xmldsig-c29b55c3-1419-4834-8e58-3c663bee780b-sigvalue");
        gen.put_SignedInfoCanonAlg("C14N");
        gen.put_SignedInfoDigestMethod("sha256");

        // Create an Object to be added to the Signature.
        CkXml object1 = new CkXml();
        object1.put_Tag("xades:QualifyingProperties");
        object1.AddAttribute("Target", "#xmldsig-c29b55c3-1419-4834-8e58-3c663bee780b");
        object1.AddAttribute("xmlns:xades", "http://uri.etsi.org/01903/v1.3.2#");
        object1.AddAttribute("xmlns:xades141", "http://uri.etsi.org/01903/v1.4.1#");
        object1.UpdateAttrAt("xades:SignedProperties", true, "Id", "xmldsig-c29b55c3-1419-4834-8e58-3c663bee780b-signedprops");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningTime", "TO BE GENERATED BY CHILKAT");
        object1.UpdateAttrAt("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert|xades:CertDigest|ds:DigestMethod", true, "Algorithm", "http://www.w3.org/2001/04/xmlenc#sha256");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert|xades:CertDigest|ds:DigestValue", "TO BE GENERATED BY CHILKAT");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert|xades:IssuerSerial|ds:X509IssuerName", "TO BE GENERATED BY CHILKAT");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert|xades:IssuerSerial|ds:X509SerialNumber", "TO BE GENERATED BY CHILKAT");
        object1.UpdateAttrAt("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert[1]|xades:CertDigest|ds:DigestMethod", true, "Algorithm", "http://www.w3.org/2001/04/xmlenc#sha256");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert[1]|xades:CertDigest|ds:DigestValue", "TO BE GENERATED BY CHILKAT");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert[1]|xades:IssuerSerial|ds:X509IssuerName", "TO BE GENERATED BY CHILKAT");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert[1]|xades:IssuerSerial|ds:X509SerialNumber", "TO BE GENERATED BY CHILKAT");
        object1.UpdateAttrAt("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert[2]|xades:CertDigest|ds:DigestMethod", true, "Algorithm", "http://www.w3.org/2001/04/xmlenc#sha256");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert[2]|xades:CertDigest|ds:DigestValue", "TO BE GENERATED BY CHILKAT");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert[2]|xades:IssuerSerial|ds:X509IssuerName", "TO BE GENERATED BY CHILKAT");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SigningCertificate|xades:Cert[2]|xades:IssuerSerial|ds:X509SerialNumber", "TO BE GENERATED BY CHILKAT");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SignaturePolicyIdentifier|xades:SignaturePolicyId|xades:SigPolicyId|xades:Identifier", "https://facturaelectronica.dian.gov.co/politicadefirma/v2/politicadefirmav2.pdf");
        object1.UpdateAttrAt("xades:SignedProperties|xades:SignedSignatureProperties|xades:SignaturePolicyIdentifier|xades:SignaturePolicyId|xades:SigPolicyHash|ds:DigestMethod", true, "Algorithm", "http://www.w3.org/2001/04/xmlenc#sha256");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SignaturePolicyIdentifier|xades:SignaturePolicyId|xades:SigPolicyHash|ds:DigestValue", "dMoMvtcG5aIzgYo0tIsSQeVJBDnUnfSOfBpxXrmor0Y=");
        object1.UpdateChildContent("xades:SignedProperties|xades:SignedSignatureProperties|xades:SignerRole|xades:ClaimedRoles|xades:ClaimedRole", "supplier");

        gen.AddObject("", object1.getXml(), "", "");

        // -------- Reference 1 --------
        gen.AddSameDocRef("", "sha256", "", "", "");
        gen.SetRefIdAttr("", "xmldsig-c29b55c3-1419-4834-8e58-3c663bee780b-ref0");

        // -------- Reference 2 --------
        gen.AddObjectRef("xmldsig-c29b55c3-1419-4834-8e58-3c663bee780b-signedprops", "sha256", "", "", "http://uri.etsi.org/01903#SignedProperties");

        
        // Provide a certificate + private key. (PFX password is test123)
        CkCert cert = new CkCert();
        success = cert.LoadPfxFile("/opt/Colombia/Certificados/Certificado2022.pfx", "AMRibnZLUVogPMMY");
        if (success != true) {
            System.out.println(cert.lastErrorText());
            return "666";
        }

        gen.SetX509Cert(cert, true);

        gen.put_KeyInfoType("X509Data");
        gen.put_X509Type("Certificate");

        // Load XML to be signed...
        CkStringBuilder sbXml = new CkStringBuilder();
        xmlToSign.GetXmlSb(sbXml);

        gen.put_Behaviors("IndentedSignature");

        // Sign the XML...
        success = gen.CreateXmlDSigSb(sbXml);
        if (success != true) {
            System.out.println(gen.lastErrorText());
            return "666";
        }

        // -----------------------------------------------
        // Save the signed XML to a file.
        success = sbXml.WriteFile("/Users/jljg/Downloads/signedXml.xml", "utf-8", false);
        System.out.println(sbXml.getAsString());
        // ----------------------------------------
        // Verify the signatures we just produced...
        CkXmlDSig verifier = new CkXmlDSig();
        success = verifier.LoadSignatureSb(sbXml);
        if (success != true) {
            System.out.println(verifier.lastErrorText());
            return "";
        }

        int numSigs = verifier.get_NumSignatures();
        int verifyIdx = 0;
        while (verifyIdx < numSigs) {
            verifier.put_Selector(verifyIdx);
            boolean verified = verifier.VerifySignature(true);
            if (verified != true) {
                System.out.println(verifier.lastErrorText());
                return "";
            }

            verifyIdx = verifyIdx + 1;
        }

        System.out.println("All signatures were successfully verified.");

        Resultado = sbXml.getAsString().getBytes().toString();

        return Resultado;

    }

    private static String toSHA384(String idSoft, String pin, String Docto) throws NoSuchAlgorithmException {
        String response = "";
        String data = idSoft + pin + Docto;
        MessageDigest md = MessageDigest.getInstance("SHA-384");
        md.update(data.getBytes());
        byte byteData[] = md.digest();
        //convert the byte to hex format method 1
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < byteData.length; i++) {
            sb.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
        }
        System.out.println("Hex format : " + sb.toString());
        response = sb.toString();
        return response;
    }

    private static String toSHA384(String id) throws NoSuchAlgorithmException {
        String response = "";
        String data = id;
        MessageDigest md = MessageDigest.getInstance("SHA-384");
        md.update(data.getBytes());
        byte byteData[] = md.digest();
        //convert the byte to hex format method 1
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < byteData.length; i++) {
            sb.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
        }
        System.out.println("Hex format : " + sb.toString());
        response = sb.toString();
        return response;
    }

}
