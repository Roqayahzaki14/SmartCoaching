
package smartcoaching;

/**
 *
 * @author roqayahzaki
 */
public class SupabaseStorage {

    private static final String URL = "https://fplpyguhecxiguhyagxh.supabase.co";
    private static final String KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImZwbHB5Z3VoZWN4aWd1aHlhZ3hoIiwicm9sZSI6ImFub24iLCJpYXQiOjE3OTUxMDY4NDAsImV4cCI6MjExMDY4Mjg0MH0.mCDSiisrspYBiBy8zI-8HvvzbGoaexs1Yr2WfoBM8Pk";  
    private static final String BUCKET = "plans";

    public static String uploadPdf(String fileName, byte[] pdf) throws Exception {
        var req = java.net.http.HttpRequest.newBuilder()
            .uri(java.net.URI.create(URL + "/storage/v1/object/" + BUCKET + "/" + fileName))
            .header("apikey", KEY)
            .header("Authorization", "Bearer " + KEY)   
            .header("Content-Type", "application/pdf")
            .POST(java.net.http.HttpRequest.BodyPublishers.ofByteArray(pdf))
            .build();

        var res = java.net.http.HttpClient.newHttpClient()
            .send(req, java.net.http.HttpResponse.BodyHandlers.ofString());

        if (res.statusCode() != 200)
            throw new RuntimeException("Upload failed: " + res.statusCode() + " " + res.body());

        return URL + "/storage/v1/object/public/" + BUCKET + "/" + fileName;
    }

}