package WikiViewerMain;

import Exceptions.*;
import API.*;
import java.io.IOException;
import java.util.List;
import DBmanager.*;

/**
 * Προσωρινά χρησιμοποιείται για δοκιμή 
 * των κλάσεων και μεθόδων του κάθε package
 * TODO: χειρισμός thrown exceptions
 */
public class WikiViewerMain 
{
    public static void main(String[] args) throws IOException, NetworkException, NoResultsException 
    {
        //όρος αναζήτησης
        String searchTerm = "Hellenic Train";
        
        // Αρχικοποίηση DBManager
        DBmanager db = new DBmanager();
        
        // Καταγραφή αναζήτησης στο ιστορικό
        db.addSearchToHistory(searchTerm);
        
        //δημιουργία του request URL
        WikiViewerAPI api = new WikiViewerAPI(searchTerm);
        //λήψη του json response από Wikipedia API
        String jsonResponse = api.getWikiResponse();
        /*deserialize των σχετικών στοιχείων του json response
        σε αντικείμενα Article*/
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
