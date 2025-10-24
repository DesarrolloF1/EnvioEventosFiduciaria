package com.f1.Utils;

import com.f1.entities.eventos;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

public class EnviarV2DIAN {

    public static String URLEnvio = "129.153.174.164";

    public static void zipSingleFile(File file, String zipFileName) {
        try {
            FileOutputStream fos = new FileOutputStream(zipFileName);
            ZipOutputStream zos = new ZipOutputStream(fos);
            ZipEntry ze = new ZipEntry(file.getName());
            zos.putNextEntry(ze);
            FileInputStream fis = new FileInputStream(file);
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) > 0) {
                zos.write(buffer, 0, len);
            }
            zos.closeEntry();
            zos.close();
            fis.close();
            fos.close();
            System.out.println(file.getCanonicalPath() + " is zipped to " + zipFileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static eventos EnvioFACF1(String CufeF, String NombreZIP, String NitF, String bas64F, eventos respuesta) throws IOException, JSONException, Exception {
        String StatusCode = "";
        String Descripcion = "";
        String Mensaje = "";
        String Valido = "";
        String Xml = "";
        String XmlDocumentKey = "";
        String jj2 = "";
        String XmlRes = "";
        OkHttpClient client = (new OkHttpClient.Builder()).readTimeout(45L, TimeUnit.SECONDS).build();
        NombreZIP = NombreZIP.substring(NombreZIP.lastIndexOf("\\") + 1, NombreZIP.length());
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\r\n\"cufe\": \"" + CufeF + "\",\r\n\"nombre\": \"" + NombreZIP + "\",\r\n\"nit\": \" " + NitF + "\",\r\n\"xml\": \"" + bas64F + "\"\r\n}");
        Request request = (new Request.Builder()).url("http://" + URLEnvio + "/ServicioDian/service/prod/SendEventUpdateStatus").post(body).addHeader("Content-Type", "application/json").addHeader("Cache-Control", "no-cache").build();
//    Request request = (new Request.Builder()).url("http://" + URLEnvio + "/ServicioDian/service/QA/SendEventUpdateStatus").post(body).addHeader("Content-Type", "application/json").addHeader("Cache-Control", "no-cache").build();
        Response responses = client.newCall(request).execute();
        String jj = responses.body().string();
//        System.out.println("" + jj);
        try {
            JSONObject jsonObject2 = new JSONObject(jj);
            try {
                StatusCode = jsonObject2.get("StatusCode").toString();
            } catch (Exception e) {
                StatusCode = "";
            }
            try {
                Descripcion = jsonObject2.get("Descripcion").toString();
            } catch (Exception e) {
                Descripcion = "";
            }
            try {
                Mensaje = jsonObject2.get("Mensaje").toString();
            } catch (Exception e) {
                Mensaje = "";
            }
            try {
                Valido = jsonObject2.get("Valido").toString();
            } catch (Exception e) {
                Valido = "";
            }
            try {
                Xml = jsonObject2.get("Xml").toString();
            } catch (Exception e) {
                Xml = "";
            }
            try {
                XmlDocumentKey = jsonObject2.get("XmlDocumentKey").toString();
            } catch (Exception e) {
                XmlDocumentKey = "";
            }
            respuesta.setStatusCode(StatusCode);
            respuesta.setDescripcion(Descripcion);
            respuesta.setMensaje(Mensaje);
            respuesta.setValido(Valido);
            respuesta.setXml(Xml);
            respuesta.setXmlDocumentKey(XmlDocumentKey);
//        System.out.println(Xml);
            System.out.println(Descripcion);
            System.out.println(Mensaje);
            return respuesta;
        } catch (JSONException ex) {

            System.out.println("Error al recuperar respuesta JSON " + ex.getLocalizedMessage());
            return null;
        }

    }

//  public static String EnvioFACHabilita(String CufeF, String NombreZIP, String NitF, String bas64F, String testSetid) throws IOException, JSONException, Exception {
//    String ZipKey = "";
//    OkHttpClient client = (new OkHttpClient.Builder()).readTimeout(45L, TimeUnit.SECONDS).build();
//    NombreZIP = NombreZIP.substring(NombreZIP.lastIndexOf("\\") + 1, NombreZIP.length());
//    MediaType mediaType = MediaType.parse("application/json");
//    RequestBody body = RequestBody.create(mediaType, "{\r\n\"cufe\": \"" + CufeF + "\",\r\n\"testSetid\": \"" + testSetid + "\",\r\n\"nombre\": \"" + NombreZIP + "\",\r\n\"nit\": \" " + NitF + "\",\r\n\"xml\": \"" + bas64F + "\"\r\n}");
//    Request request = (new Request.Builder()).url("http://" + URLEnvio + "/ServicioDian/service/hab/SendTestSetAsync").post(body).addHeader("Content-Type", "application/json").addHeader("Cache-Control", "no-cache").build();
//    Response responses = client.newCall(request).execute();
//    String jj = responses.body().string();
//    System.out.println(jj);
//    JSONObject jsonObject2 = new JSONObject(jj);
//    System.out.println(jsonObject2);
//    ZipKey = jsonObject2.get("ZipKey").toString();
//    return ZipKey;
//  }
//  
//  public static String EnvioTrackIDProd(String CufeF, String NitF, String trackidF) throws IOException, JSONException, Exception {
//    String ZipKey = "";
//    String XmlRes = "";
//    OkHttpClient client = (new OkHttpClient.Builder()).readTimeout(45L, TimeUnit.SECONDS).build();
//    client.connectTimeoutMillis();
//    MediaType mediaType = MediaType.parse("application/json");
//    RequestBody body = RequestBody.create(mediaType, "{\r\n\"cufe\": \"" + CufeF + "\",\r\n\"trackid\": \"" + trackidF + "\",\r\n\"nit\": \" " + NitF + "\"\r\n}");
//    Request request = (new Request.Builder()).url("http://" + URLEnvio + "/ServicioDian/service/StatusDIANProd/Trackid").post(body).addHeader("Content-Type", "application/json").addHeader("Cache-Control", "no-cache").build();
//    Response responses = client.newCall(request).execute();
//    String jj = responses.body().string();
//    System.out.println(jj);
//    return jj;
//  }
//  
//  public static String ObtienexmlDIAN(String CufeF, String NitF, String trackidF) throws IOException, JSONException, Exception {
//    String ZipKey = "";
//    String XmlRes = "";
//    OkHttpClient client = (new OkHttpClient.Builder()).readTimeout(45L, TimeUnit.SECONDS).build();
//    client.connectTimeoutMillis();
//    MediaType mediaType = MediaType.parse("application/json");
//    RequestBody body = RequestBody.create(mediaType, "{\r\n\"cufe\": \"" + CufeF + "\",\r\n\"trackid\": \"" + trackidF + "\",\r\n\"nit\": \" " + NitF + "\"\r\n}");
//    Request request = (new Request.Builder()).url("http://" + URLEnvio + "/ServicioDian/service/XmlByDocumentKey/Trackid").post(body).addHeader("Content-Type", "application/json").addHeader("Cache-Control", "no-cache").build();
//    Response responses = client.newCall(request).execute();
//    String jj = responses.body().string();
//    System.out.println(jj);
//    return jj;
//  }
//  
//  public static String EnvioTrackIDPrue(String CufeF, String NitF, String trackidF) throws IOException, JSONException, Exception {
//    String ZipKey = "";
//    String XmlRes = "";
//    OkHttpClient client = (new OkHttpClient.Builder()).readTimeout(45L, TimeUnit.SECONDS).build();
//    MediaType mediaType = MediaType.parse("application/json");
//    RequestBody body = RequestBody.create(mediaType, "{\r\n\"cufe\": \"" + CufeF + "\",\r\n\"trackid\": \"" + trackidF + "\",\r\n\"nit\": \" " + NitF + "\"\r\n}");
//    Request request = (new Request.Builder()).url("http://" + URLEnvio + "/ServicioDian/service/StatusDIAN/Trackid").post(body).addHeader("Content-Type", "application/json").addHeader("Cache-Control", "no-cache").build();
//    Response responses = client.newCall(request).execute();
//    String jj = responses.body().string();
//    System.out.println(jj);
//    return jj;
//  }
//  
//  public static String EnvioTrackID(String CufeF, String NitF, String trackidF) throws IOException, JSONException, Exception {
//    String ZipKey = "";
//    String XmlRes = "";
//    OkHttpClient client = (new OkHttpClient.Builder()).readTimeout(45L, TimeUnit.SECONDS).build();
//    MediaType mediaType = MediaType.parse("application/json");
//    RequestBody body = RequestBody.create(mediaType, "{\r\n\"cufe\": \"" + CufeF + "\",\r\n\"trackid\": \"" + trackidF + "\",\r\n\"nit\": \" " + NitF + "\"\r\n}");
//    Request request = (new Request.Builder()).url("http://" + URLEnvio + "/ServicioDian/service/StatusDIANZIP/Trackid").post(body).addHeader("Content-Type", "application/json").addHeader("Cache-Control", "no-cache").build();
//    Response responses = client.newCall(request).execute();
//    String jj = responses.body().string();
//    System.out.println(jj);
//    return jj;
//  }
}
