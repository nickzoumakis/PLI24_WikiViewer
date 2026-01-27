package WikiViewerMain;

import java.util.List;
import java.util.ArrayList;
import com.google.gson.annotations.Expose;

/**
 * class Articles: αποτελείται από επιμέρους αντικείμενα
 * Article (με σχέση συναρμολόγησης - aggregation) σε λίστα.
 * Υλοποιεί την αποθήκευση των περιεχομένων του πεδίου search
 * @author nickz
 */

public class Articles 
{
    //expose annotation στο πεδίο search
    //που περιέχει τα αποτελέσματα των άρθρων
    //(τα υπόλοιπα θα αγνοηθούν από το gson builder)
    @Expose (deserialize = true)
    
    //δομή πεδίου search στο json:
    /*"search":[ 
                {<πεδία ανα άρθρο(ns, title, pageid, etc>}, 
                {...}, 
                ... 
                ] 
    -> αποθηκεύεται σε τύπο List με Article objects*/
    
    private List <Article> search = new ArrayList <>();
    
    public List getArticles()
    {
        return this.search;
    }
}
