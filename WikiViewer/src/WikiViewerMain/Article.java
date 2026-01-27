package WikiViewerMain;

import com.google.gson.annotations.Expose;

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
    //όπως και στην Αrticles, κάνουμε expose μόνο τα πεδία
    //που μας ενδιαφέρουν στον gson builder: title, snippet & timestamp
    @Expose
    private String title;
    @Expose
    private String snippet;
    @Expose
    private String timestamp;
    
    public String getTitle()
    {
        return this.title;
    }
    
    public String getSnippet()
    {
        return this.snippet;
    }
}
