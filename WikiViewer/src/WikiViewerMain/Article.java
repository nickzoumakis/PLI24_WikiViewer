package WikiViewerMain;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.ISODateTimeFormat;
/**
 * To class Article περιέχει όλα τα πεδία
 * του κάθε array element του search, δηλαδή
 * τα στοιχεία των άρθρων που επέστρεψε η αναζήτηση
 */
public class Article 
{
    //TODO: HTML tag removal από snippet
    //TODO: getters για ό,τι χρειαστεί η WikiViewer
    
    //πεδία ανα άρθρο στο json (παράδειγμα):
    /*
       {
        "ns": 0,
        "title": "Ελλάδα",
        "pageid": 412,
        "size": 185432,
        "wordcount": 18210,
        "snippet": "Η <span class=\"searchmatch\">Ελλάδα</span> (επίσημα: Ελληνική Δημοκρατία), είναι χώρα της Νοτιοανατολικής Ευρώπης...",
        "timestamp": "2024-03-15T10:00:00Z"
       }
    */
    //όπως και στην Αrticles, δηλώνουμε  μόνο τα πεδία
    //που μας ενδιαφέρουν στον gson builder: title, snippet & timestamp
    private String title;
    private String snippet;
    private String timestamp;
    
    //μέθοδος που εκτελεί τη μορφοποίηση των αποτελεσμάτων
    //σε πιο εύκολα αναγνώσιμη μορφή
    public void parseData()
    {
        this.removeHTML();
        this.parseDateTime();
    }
    
    //αφαιρεί τα html tags από το κείμενο του snippet
    //και ενημερώνει το πεδίο του class ώστε να επιστρέφεται
    //το καθαρό κείμενο όταν καλειται το getter
    private void removeHTML()
    {
        Document snip = Jsoup.parse(this.snippet);
        this.snippet = snip.text();
    }
    
    //μορφοποιεί το timestamp μέσω της jodatime βιβλιοθήκης
    //από ISO 8601 σε dd/MM/yyyy - HH:mm
    private void parseDateTime()
    {
        DateTimeFormatter parser = ISODateTimeFormat.dateTimeParser();
        
        DateTime dt = parser.parseDateTime(this.timestamp);
        
        //επιλογή φορματ εμφάνισης του timestamp
        DateTimeFormatter formatter = DateTimeFormat.forPattern("dd/MM/yyyy - HH:mm");
       
        this.timestamp = formatter.print(dt);
    }
    //getter methods
    public String getTitle()
    {
        return this.title;
    }
    
    public String getSnippet()
    {
        return this.snippet;
    }
    
    public String getTimeStamp()
    {
        return this.timestamp;
    }
}
