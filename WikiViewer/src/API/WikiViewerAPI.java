package API;

import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Διαμορφώνει το request url για το Wikipedia API με βάση τον όρο αναζήτησης
 * και λαμβάνει απάντηση σε String
 */
public class WikiViewerAPI 
{
    private String urlToGet;
    
    /**
     * Constructor class με όρισμα
     * @param searchTerm ο όρος αναζήτησης του χρήστη
     */
    public WikiViewerAPI(String searchTerm)
    {
        this.urlToGet = 
                "https://el.wikipedia.org/w/api.php?action=query&list=search&srsearch=" 
                + searchTerm + 
                "&format=json";
    }
    
    /**
     * Στέλνει αίτημα στο Wikipedia API και λαμβάνει response
     * @return response body ως String
     * @throws IOException εάν το αίτημα δεν είναι επιτυχές
     */
    public String getWikiResponse() throws IOException
    {
        OkHttpClient client = new OkHttpClient();

        // build request με user agent header ώστε να γίνει αποδεκτό από το API
        Request request = new Request.Builder()
            .url(this.urlToGet)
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
