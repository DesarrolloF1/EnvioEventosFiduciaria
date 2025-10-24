/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.Utils;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Juan Luis
 */
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyStoreException;
import java.security.cert.X509Certificate;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.xml.security.c14n.Canonicalizer;
import org.apache.xml.security.signature.XMLSignature;
import org.apache.xml.security.transforms.Transforms;
import org.apache.xml.security.utils.Constants;
import org.apache.xml.security.algorithms.MessageDigestAlgorithm;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;
import xades4j.UnsupportedAlgorithmException;
import xades4j.XAdES4jException;
import xades4j.algorithms.Algorithm;
import xades4j.algorithms.CanonicalXMLWithComments;
import xades4j.algorithms.GenericAlgorithm;
import xades4j.production.DataObjectReference;
import xades4j.production.SignedDataObjects;
import xades4j.production.XadesEpesSigningProfile;
import xades4j.production.XadesSignatureResult;
import xades4j.production.XadesSigner;
import xades4j.production.XadesSigningProfile;
import xades4j.properties.DataObjectDesc;
import xades4j.properties.DataObjectTransform;
import xades4j.properties.ObjectIdentifier;
import xades4j.properties.SignaturePolicyBase;
import xades4j.properties.SignaturePolicyIdentifierProperty;
import xades4j.properties.SignaturePolicyImpliedProperty;
import xades4j.properties.SignerRoleProperty;
import xades4j.properties.SigningTimeProperty;
import xades4j.providers.AlgorithmsProviderEx;
import xades4j.providers.BasicSignatureOptionsProvider;
import xades4j.providers.KeyingDataProvider;
import xades4j.providers.SignaturePolicyInfoProvider;
import xades4j.providers.SignaturePropertiesCollector;
import xades4j.providers.SignaturePropertiesProvider;
import xades4j.providers.SigningCertChainException;
import xades4j.providers.impl.FileSystemKeyStoreKeyingDataProvider;
import xades4j.providers.impl.KeyStoreKeyingDataProvider;
import xades4j.providers.impl.KeyStoreKeyingDataProvider.SigningCertSelector;
import xades4j.verification.UnexpectedJCAException;
import xades4j.algorithms.CanonicalXMLWithoutComments;
import xades4j.algorithms.ExclusiveCanonicalXMLWithoutComments;
import xades4j.properties.IdentifierType;

public class firmaXAdES1V2 {

    private static void signWithoutIDEnveloped(String outputPath, XadesSigner signer) throws TransformerFactoryConfigurationError, XAdES4jException, TransformerConfigurationException, TransformerException, IOException, FileNotFoundException {

        // Copy source doc into target document
        Document sourceDoc = getDocument("C:\\DIAN\\V2\\F1V2.xml");
        sourceDoc.setDocumentURI(null);

        writeXMLToFile(sourceDoc, outputPath);

        sourceDoc = getDocument(outputPath);

        Node signatureParent = sourceDoc.getDocumentElement().getElementsByTagName("ext:ExtensionContent ").item(1);
        Element elementToSign = sourceDoc.getDocumentElement();
        String refUri;
        System.out.println("Data " + signatureParent.getNodeName());
        if (elementToSign.hasAttribute("Id")) {
            System.out.println("97");
            refUri = '#' + elementToSign.getAttribute("Id");
        } else {
            System.out.println("99");
            if (elementToSign.getParentNode().getNodeType() != Node.DOCUMENT_NODE) {
                throw new IllegalArgumentException("Element without Id must be the document root");
            }
            refUri = "";
        }

        DataObjectDesc dataObjRef = new DataObjectReference(refUri).withTransform(new DataObjectTransform(Transforms.TRANSFORM_ENVELOPED_SIGNATURE));
        XadesSignatureResult result = signer.sign(new SignedDataObjects(dataObjRef), signatureParent);

        writeXMLToFile(sourceDoc, outputPath);
    }

    /**
     * Metodo para escribir el contenido del XML en un archivo
     *
     * @param doc parametros que define la clase del documento
     * @param outputPath parametro que define la ruta del archivo en la se
     * escribir la informacion del xml
     * @throws IOException
     * @throws TransformerConfigurationException
     * @throws TransformerFactoryConfigurationError
     * @throws TransformerException
     * @throws FileNotFoundException
     */
    private static void writeXMLToFile(Document doc, String outputPath) throws IOException, TransformerConfigurationException, TransformerFactoryConfigurationError, TransformerException, FileNotFoundException {
        // Write the output to a file
        Source source = new DOMSource(doc);

        // Prepare the output file
        File outFile = new File(outputPath);
        outFile.getParentFile().mkdirs();
        outFile.createNewFile();
        FileOutputStream fos = new FileOutputStream(outFile);

        StreamResult result = new StreamResult(fos);

        // Write the DOM document to the file
        Transformer xformer = TransformerFactory.newInstance().newTransformer();
        xformer.transform(source, result);

        fos.close();
    }

    /**
     * Metodo para cargar un documento de un archivo XML
     *
     * @param path la ruta del archivo
     * @return El documento extraído del archivo
     */
    private static Document getDocument(String path) {
        try {
            // Load the XML to append the signature to.
//            File fXmlFile = new File(path);
//            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
//            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
//            Document doc = dBuilder.parse(fXmlFile);
//            doc.getDocumentElement().normalize();
//            return doc;
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            return builder.parse(new ByteArrayInputStream(path.getBytes("UTF-8")));
        } catch (SAXException ex) {
            ex.printStackTrace();
            return null;
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    /**
     * Metodo para obtener el CUFE de la factura
     *
     * @param xml ruta del archivo del xml
     * @return
     */
    public String getCufe(String xml) {
        String cufe = "";
        try {
            // Load the XML to append the signature to.
//            File fXmlFile = new File(path);
//            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
//            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
//            Document doc = dBuilder.parse(fXmlFile);
//            doc.getDocumentElement().normalize();
//            return doc;
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes("UTF-8")));
            cufe = doc.getDocumentElement().getElementsByTagName("cbc:UUID").item(0).getTextContent();
        } catch (SAXException ex) {
            ex.printStackTrace();
            return "";
        } catch (IOException ex) {
            ex.printStackTrace();
            return "";
        } catch (Exception ex) {
            //ex.printStackTrace();
            return "";
        }
        return cufe;
    }

    /**
     * Metodo para obtener un proveedor de datos clave
     *
     * @param pfxPath ruta del archivo pfx
     * @param password clave del archivo pfx
     * @return la clave del proveedor de datos
     * @throws KeyStoreException
     * @throws SigningCertChainException
     * @throws UnexpectedJCAException
     */
    private static KeyingDataProvider getKeyingDataProvider(String pfxPath, final String password) throws KeyStoreException, SigningCertChainException, UnexpectedJCAException {
        KeyingDataProvider keyingProvider = new FileSystemKeyStoreKeyingDataProvider("pkcs12", pfxPath, new SigningCertSelector() {

            @Override
            public X509Certificate selectCertificate(List<X509Certificate> list) {
                return list.get(0);
            }
        }, new KeyStoreKeyingDataProvider.KeyStorePasswordProvider() {

            @Override
            public char[] getPassword() {
                return password.toCharArray();
            }
        }, new KeyStoreKeyingDataProvider.KeyEntryPasswordProvider() {

            @Override
            public char[] getPassword(String string, X509Certificate xc) {
                return password.toCharArray();
            }
        }, true);
        if (keyingProvider.getSigningCertificateChain().isEmpty()) {
            throw new IllegalArgumentException("Cannot initialize keystore with path " + pfxPath);
        }
        return keyingProvider;
    }

    /**
     * Metodo para obtener el documento XML
     *
     * @param xmlFilePath ruta del archivo XML
     * @return el documento XML
     */
    private static Document getXmlDocument(String xmlFilePath) {
        Document doc = null;
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        try {
            doc = dbf.newDocumentBuilder().parse(new FileInputStream(xmlFilePath));
        } catch (ParserConfigurationException ex) {
            ex.printStackTrace();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (SAXException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return doc;
    }

    /**
     * Metodo para generar la firma y sellar XML
     *
     * @param xml ruta del archivo XML
     * @param certificado ruta del Certificado
     * @param password Clave del certificado
     * @param role rol
     * @param tipoDoc tipo del documento
     * @return la firma de tipo String
     */
    public String generarFirma(String xml, String certificado, String password, final String role, String tipoDoc, Date fechaenvio) {
        String xmlSellado = "";

        //Local
//       certificado="C:\\home\\Colombia\\Certificados\\Certificado2022.pfx";
//        certificado = "/opt/Colombia/Certificados/Certificado2022.pfx";
//        password = "AMRibnZLUVogPMMY";

        certificado = "/home/Colombia/Certificados/Certificado2024.pfx";
        password = "7y6cCHQDa2";

        try {
            KeyingDataProvider keyingProvider = getKeyingDataProvider(certificado, password);
            XadesSigningProfile p;
            p = new XadesEpesSigningProfile(keyingProvider, new SignaturePolicyInfoProvider() {
                @Override
                public SignaturePolicyBase getSignaturePolicy() {
                    try {
                        return new SignaturePolicyIdentifierProperty(
                                new ObjectIdentifier("https://facturaelectronica.dian.gov.co/politicadefirma/v2/politicadefirmav2.pdf"),
                                new ByteArrayInputStream(Files.readAllBytes(Paths.get("/home/Colombia/Politica/politicadefirmav2.pdf")))
                        //                                new ByteArrayInputStream(Files.readAllBytes(Paths.get("C:\\home\\Colombia\\Certificados\\politicadefirmav2.pdf")))
                        );

                    } catch (IOException ex) {
                        Logger.getLogger(firmaXAdES1V2.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    return null;
                }
            });
            p.withBasicSignatureOptionsProvider(new BasicSignatureOptionsProvider() {

                @Override
                public boolean includeSigningCertificate() {
                    return true;
                }

                @Override
                public boolean includePublicKey() {
                    return false;
                }

                @Override
                public boolean signSigningCertificate() {
                    return false;
                }
            });
            p.withAlgorithmsProviderEx(new AlgorithmsProviderEx() {
                @Override
                public Algorithm getSignatureAlgorithm(String string) throws UnsupportedAlgorithmException {
                    //return new GenericAlgorithm(XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA1);
                    return new GenericAlgorithm(XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA256);
                }

                @Override
                public Algorithm getCanonicalizationAlgorithmForSignature() {
                    // return new GenericAlgorithm(Canonicalizer.ALGO_ID_C14N_OMIT_COMMENTS);
                    return new CanonicalXMLWithoutComments();
                    //return new CanonicalXMLWithComments();
                }

                @Override
                public Algorithm getCanonicalizationAlgorithmForTimeStampProperties() {
                    //return new GenericAlgorithm(Canonicalizer.ALGO_ID_C14N_EXCL_OMIT_COMMENTS);
                    return new ExclusiveCanonicalXMLWithoutComments();
                }

                @Override
                public String getDigestAlgorithmForDataObjsReferences() {

                    return MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA256;
                    // return Constants.ALGO_ID_DIGEST_SHA1;
                    // return new GenericAlgorithm(XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA512);
                }

                @Override
                public String getDigestAlgorithmForReferenceProperties() {
                    return MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA256;
//return Constants.ALGO_ID_DIGEST_SHA1;
                }

                @Override
                public String getDigestAlgorithmForTimeStampProperties() {
                    // return Constants.ALGO_ID_DIGEST_SHA1;
                    return MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA256;
                }
            }
            );

            p.withSignaturePropertiesProvider(new SignaturePropertiesProvider() {
                @Override
                public void provideProperties(SignaturePropertiesCollector signedPropsCol) {
                    TimeZone zone = TimeZone.getTimeZone(TimeZone.getTimeZone("GMT-5").getID());
                    GregorianCalendar calendar = new GregorianCalendar(zone);
                    calendar.setTime(new Date());

                    calendar.setTime(fechaenvio);
                    //  calendar.add(Calendar.HOUR, -144);
                    // calendar.add(Calendar.SECOND, -1);

                    signedPropsCol.setSigningTime(new SigningTimeProperty(calendar));
                    signedPropsCol.setSignerRole(new SignerRoleProperty(role));
                }
            });

//            p.withSignaturePropertiesProvider(new SignaturePropertiesProvider() {
//
//                @Override
//                public void provideProperties(SignaturePropertiesCollector spc) {
//                  spc.setSigningTime(new SigningTimeProperty());
//                }
//            });
            XadesSigner signer = p.newSigner();
            Document sourceDoc = getDocument(xml);

//            Node extensions = sourceDoc.getDocumentElement().getElementsByTagName("ext:UBLExtensions").item(0);
//            Element SignExtension = sourceDoc.createElement("ext:UBLExtension");
//            Element SignExtensionContent = sourceDoc.createElement("ext:ExtensionContent");
//            SignExtension.appendChild(SignExtensionContent);
//            extensions.appendChild(SignExtension);
            try {
                StringWriter sw = new StringWriter();
                TransformerFactory tf = TransformerFactory.newInstance();
                Transformer transformer = tf.newTransformer();
                //     transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
                //     transformer.setOutputProperty(OutputKeys.METHOD, "xml");
                //    transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
                transformer.transform(new DOMSource(sourceDoc), new StreamResult(sw));
                //   System.out.println("++++++ antes del sello " + sw.toString());
            } catch (Exception ex) {
                throw new RuntimeException("Error converting to String", ex);
            }

            Node signatureParent = null;
            if (tipoDoc.equals("5") || tipoDoc.equals("6")) {
                signatureParent = sourceDoc.getDocumentElement().getElementsByTagName("ext:ExtensionContent").item(1);
            } else {
                signatureParent = sourceDoc.getDocumentElement().getElementsByTagName("ext:ExtensionContent").item(1);
            }
            Element elementToSign = sourceDoc.getDocumentElement();
            String refUri;
            System.out.println("Data " + signatureParent.getNodeName());
            if (elementToSign.hasAttribute("Id")) {
                System.out.println("97");
                refUri = '#' + elementToSign.getAttribute("Id");
            } else {
                System.out.println("99");
                if (elementToSign.getParentNode().getNodeType() != Node.DOCUMENT_NODE) {
                    throw new IllegalArgumentException("Element without Id must be the document root");
                }
                //refUri = "#KeyInfo";
                refUri = "";
            }

            DataObjectDesc dataObjRef = new DataObjectReference(refUri).withTransform(new DataObjectTransform(Transforms.TRANSFORM_ENVELOPED_SIGNATURE));
            XadesSignatureResult result = signer.sign(new SignedDataObjects(dataObjRef), signatureParent);

            try {
                StringWriter sw = new StringWriter();
                TransformerFactory tf = TransformerFactory.newInstance();
                Transformer transformer = tf.newTransformer();
//                transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
//                transformer.setOutputProperty(OutputKeys.METHOD, "xml");
//                transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
                transformer.transform(new DOMSource(sourceDoc), new StreamResult(sw));
                return sw.toString();
            } catch (Exception ex) {
                throw new RuntimeException("Error converting to String", ex);
            }
            //writeXMLToFile(sourceDoc, outputPath);
        } catch (Exception e) {
            System.out.println("Ocurrio un error durante la generacion del sellado de la factura " + e.getMessage());
            xmlSellado = "QWERTYU al generar el sello del comprobante " + e.getMessage();
            e.printStackTrace();
        }
        return xmlSellado;
    }

    public String generarFirma(String xml, String certificado, String password, final String role, String tipoDoc) {
        String xmlSellado = "";

        //Local
        //certificado="/opt/Colombia/////Certificados/Certificado2020.pfx";
        try {
            KeyingDataProvider keyingProvider = getKeyingDataProvider(certificado, password);
            XadesSigningProfile p;
            p = new XadesEpesSigningProfile(keyingProvider, new SignaturePolicyInfoProvider() {
                @Override
                public SignaturePolicyBase getSignaturePolicy() {
                    try {
                        return new SignaturePolicyIdentifierProperty(
                                new ObjectIdentifier("https://facturaelectronica.dian.gov.co/politicadefirma/v2/politicadefirmav2.pdf"),
                                new ByteArrayInputStream(Files.readAllBytes(Paths.get("/home/Colombia/Politica/politicadefirmav2.pdf")))
                        );

                    } catch (IOException ex) {
                        Logger.getLogger(firmaXAdES1V2.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    return null;
                }
            });
            p.withBasicSignatureOptionsProvider(new BasicSignatureOptionsProvider() {

                @Override
                public boolean includeSigningCertificate() {
                    return true;
                }

                @Override
                public boolean includePublicKey() {
                    return false;
                }

                @Override
                public boolean signSigningCertificate() {
                    return false;
                }
            });
            p.withAlgorithmsProviderEx(new AlgorithmsProviderEx() {
                @Override
                public Algorithm getSignatureAlgorithm(String string) throws UnsupportedAlgorithmException {
                    //return new GenericAlgorithm(XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA1);
                    return new GenericAlgorithm(XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA256);
                }

                @Override
                public Algorithm getCanonicalizationAlgorithmForSignature() {
                    // return new GenericAlgorithm(Canonicalizer.ALGO_ID_C14N_OMIT_COMMENTS);
                    return new CanonicalXMLWithoutComments();
                    //return new CanonicalXMLWithComments();
                }

                @Override
                public Algorithm getCanonicalizationAlgorithmForTimeStampProperties() {
                    //return new GenericAlgorithm(Canonicalizer.ALGO_ID_C14N_EXCL_OMIT_COMMENTS);
                    return new ExclusiveCanonicalXMLWithoutComments();
                }

                @Override
                public String getDigestAlgorithmForDataObjsReferences() {

                    return MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA256;
                    // return Constants.ALGO_ID_DIGEST_SHA1;
                    // return new GenericAlgorithm(XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA512);
                }

                @Override
                public String getDigestAlgorithmForReferenceProperties() {
                    return MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA256;
//return Constants.ALGO_ID_DIGEST_SHA1;
                }

                @Override
                public String getDigestAlgorithmForTimeStampProperties() {
                    // return Constants.ALGO_ID_DIGEST_SHA1;
                    return MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA256;
                }
            }
            );

            p.withSignaturePropertiesProvider(new SignaturePropertiesProvider() {
                @Override
                public void provideProperties(SignaturePropertiesCollector signedPropsCol) {
                    TimeZone zone = TimeZone.getTimeZone(TimeZone.getTimeZone("GMT-5").getID());
                    GregorianCalendar calendar = new GregorianCalendar(zone);
                    calendar.setTime(new Date());

                    //   calendar.setTime(fechaenvio);
                    //  calendar.add(Calendar.HOUR, -144);
                    // calendar.add(Calendar.SECOND, -1);
                    signedPropsCol.setSigningTime(new SigningTimeProperty(calendar));
                    signedPropsCol.setSignerRole(new SignerRoleProperty(role));
                }
            });

//            p.withSignaturePropertiesProvider(new SignaturePropertiesProvider() {
//
//                @Override
//                public void provideProperties(SignaturePropertiesCollector spc) {
//                  spc.setSigningTime(new SigningTimeProperty());
//                }
//            });
            XadesSigner signer = p.newSigner();
            Document sourceDoc = getDocument(xml);

//            Node extensions = sourceDoc.getDocumentElement().getElementsByTagName("ext:UBLExtensions").item(0);
//            Element SignExtension = sourceDoc.createElement("ext:UBLExtension");
//            Element SignExtensionContent = sourceDoc.createElement("ext:ExtensionContent");
//            SignExtension.appendChild(SignExtensionContent);
//            extensions.appendChild(SignExtension);
            try {
                StringWriter sw = new StringWriter();
                TransformerFactory tf = TransformerFactory.newInstance();
                Transformer transformer = tf.newTransformer();
                //     transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
                //     transformer.setOutputProperty(OutputKeys.METHOD, "xml");
                //    transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
                transformer.transform(new DOMSource(sourceDoc), new StreamResult(sw));
                //   System.out.println("++++++ antes del sello " + sw.toString());
            } catch (Exception ex) {
                throw new RuntimeException("Error converting to String", ex);
            }

            Node signatureParent = null;
            if (tipoDoc.equals("5") || tipoDoc.equals("6")) {
                signatureParent = sourceDoc.getDocumentElement().getElementsByTagName("ext:ExtensionContent").item(1);
            } else {
                signatureParent = sourceDoc.getDocumentElement().getElementsByTagName("ext:ExtensionContent").item(1);
            }
            Element elementToSign = sourceDoc.getDocumentElement();
            String refUri;
            System.out.println("Data " + signatureParent.getNodeName());
            if (elementToSign.hasAttribute("Id")) {
                System.out.println("97");
                refUri = '#' + elementToSign.getAttribute("Id");
            } else {
                System.out.println("99");
                if (elementToSign.getParentNode().getNodeType() != Node.DOCUMENT_NODE) {
                    throw new IllegalArgumentException("Element without Id must be the document root");
                }
                //refUri = "#KeyInfo";
                refUri = "";
            }

            DataObjectDesc dataObjRef = new DataObjectReference(refUri).withTransform(new DataObjectTransform(Transforms.TRANSFORM_ENVELOPED_SIGNATURE));
            XadesSignatureResult result = signer.sign(new SignedDataObjects(dataObjRef), signatureParent);

            try {
                StringWriter sw = new StringWriter();
                TransformerFactory tf = TransformerFactory.newInstance();
                Transformer transformer = tf.newTransformer();
//                transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
//                transformer.setOutputProperty(OutputKeys.METHOD, "xml");
//                transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
                transformer.transform(new DOMSource(sourceDoc), new StreamResult(sw));
                return sw.toString();
            } catch (Exception ex) {
                throw new RuntimeException("Error converting to String", ex);
            }
            //writeXMLToFile(sourceDoc, outputPath);
        } catch (Exception e) {
            System.out.println("Ocurrio un error durante la generacion del sellado de la factura " + e.getMessage());
            xmlSellado = "QWERTYU al generar el sello del comprobante " + e.getMessage();
            e.printStackTrace();
        }
        return xmlSellado;
    }
}
