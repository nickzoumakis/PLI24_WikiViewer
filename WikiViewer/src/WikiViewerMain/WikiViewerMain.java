package WikiViewerMain;

import java.io.IOException;
import java.util.List;
import com.google.gson.GsonBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
/**
 * Λειτουργικότητα:
 * Λήψη response ως json string από δεδομένο url
 * Parsing του json και δημιουργία λίστας αποτελεσμάτων articles
 * Εμφάνιση των τίτλων των αποτελεσμάτων στο console
 */
public class WikiViewerMain 
{
    public static void main(String[] args) throws IOException 
    {
        //όρος αναζήτησης
        String searchTerm = "Ελλάδα";
        
        //διαμόρφωση του url απάντησης
        String urlToGet =
                "https://el.wikipedia.org/w/api.php?action=query&list=search&srsearch=" 
                + searchTerm + 
                "&format=json";
        WikiResponse response = new WikiResponse();
        String json = response.get(urlToGet);

        //χρήση JsonParser για απομόνωση του πεδίου "query" από το json
        JsonElement jsonTree = JsonParser.parseString(json);
        JsonObject jsonObject = jsonTree.getAsJsonObject();
        JsonElement queryResults = jsonObject.get("query");

       //αρχικοποίηση gson builder και παράμετροι
        GsonBuilder builder = new GsonBuilder()
                //method disableHtmlEscaping επιστρέφει το string χωρίς
                //unicode χαρακτήρες στα HTML tags->έτοιμο για επεξεργασία
                //από Jsoup
                    .disableHtmlEscaping();
        Gson gson = builder.create();
        
        //δημιουργία Java object Articles(ArrayList από Article objects) από json
        Articles articles = gson.fromJson(queryResults, Articles.class);
        List <Article>  results = articles.getArticles();
        
        //iteration στη λίστα άρθρων, εμφάνιση στοιχείων
        int i = 0;
        for (Article a: results)
        {
            a.parseData();
            System.out.printf("%d. Τίτλος: %s, Απόσπασμα: %s, Ημερομηνία Καταχώρησης: %s%n",
                    ++i,
                    a.getTitle(),
                    a.getSnippet(),
                    a.getTimeStamp());
        }
    }  
}
