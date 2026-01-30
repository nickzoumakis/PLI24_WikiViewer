package WikiViewerMain;

import API.*;
import java.io.IOException;
import java.util.List;

/**
 * Προσωρινά χρησιμοποιείται για δοκιμή των κλάσεων και μεθόδων
 */
public class WikiViewerMain 
{
    public static void main(String[] args) throws IOException 
    {
        //όρος αναζήτησης
        String searchTerm = "Hellenic Train";
        
        //διαμόρφωση του url απάντησης
        WikiViewerAPI api = new WikiViewerAPI(searchTerm);
        String jsonResponse = api.getWikiResponse();
        jsonDeserializer deserializer = new jsonDeserializer();
        deserializer.parseData(jsonResponse);
        List <Article> results = deserializer.getArticles();
        //iteration στη λίστα άρθρων, εμφάνιση στοιχείων
        int i = 0;
        for (Article a: results)
        {
            System.out.printf("%d. Τίτλος: %s, Απόσπασμα: %s, Ημερομηνία Καταχώρησης: %s%n",
                    ++i,
                    a.getTitle(),
                    a.getSnippet(),
                    a.getTimeStamp());
        }
    }  
}
