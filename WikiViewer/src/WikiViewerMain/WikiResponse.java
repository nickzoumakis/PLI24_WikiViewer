package WikiViewerMain;

import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Δημιουργεί ένα request προς το url μέσω της run 
 * επιστρέφει ως (json) string την απάντηση από το Wiki API 
 */
public class WikiResponse 
{
  OkHttpClient client = new OkHttpClient();

  String get(String url) throws IOException 
  {
    // build request με user agent header ώστε να γίνει αποδεκτό από το API
    Request request = new Request.Builder()
        .url(url)
        .header("User-Agent", "MyJavaWikiApp/1.0 (nickzoumakis@gmail.com)") 
        .build();
    // επιστρορφή της απάντησης
    try (Response response = client.newCall(request).execute()) 
    {
        if (!response.isSuccessful())
        {
            throw new IOException("Σφάλμα " + response);
        }
        return response.body().string();
    }
  }
}
