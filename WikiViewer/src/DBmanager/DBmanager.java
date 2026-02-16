/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBmanager;

/**
 *
 * @author User
 */
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import database.Article;
import database.SearchHistory;

public class DBmanager {

    // static για να υπάρχει μόνο ένα.
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("WikiViewerPU");
    private EntityManager em;

    // Constructor για DBManager()
    public DBmanager() {
        em = emf.createEntityManager();
    }

    /**
     * Αποθηκεύει στη βάση (Article, Category, SearchHistory).
     *
     * @param object είναι το αντικείμενο για αποθήκευση
     */
    public void saveObject(Object object) {
        try {
            em.getTransaction().begin();
            em.persist(object);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback(); // Ακύρωση αν γίνει λάθος
            }
            e.printStackTrace(); // Εμφάνιση του λάθους στην κονσόλα
        }
    }

    /**
     * Επιστρέφει όλα τα αποθηκευμένα άρθρα.
     *
     * @return Λίστα άρθρων
     */
    public List<Article> getAllArticles() {
        // Επιλέγουμε τα πάντα από την κλάση Article με JPQL query
        Query q = em.createQuery("SELECT a FROM Article a", Article.class);
        return q.getResultList();
    }

    /**
     * Καταγράφει μια αναζήτηση στο Ιστορικό.
     *
     * @param keyword Η λέξη που αναζητήθηκε
     */
    public void addSearchToHistory(String keyword) {
        SearchHistory sh = new SearchHistory();
        sh.setKeyword(keyword);
        saveObject(sh);
    }
    
    public void saveApiArticle(API.Article apiArt) {
    // Δημιουργία αντικείμενο βάσης
    database.Article dbArt = new database.Article();
    
    dbArt.setTitle(apiArt.getTitle());
    dbArt.setSnippet(apiArt.getSnippet());
    dbArt.setArticleTimestamp(apiArt.getTimeStamp());
    
    saveObject(dbArt);
    }
    
    /**
     * Επιστρέφει στατιστικά αναζήτησης.
     * @return λίστα πινάκων [0]=λέξη, [1]=πλήθος, [2]=ποσοστό
     */
    public List<Object[]> getSearchStatistics() {
        Long totalSearches = (Long) em.createQuery("SELECT COUNT(s) FROM SearchHistory s").getSingleResult();
        
        if (totalSearches == null || totalSearches == 0) {
            return new java.util.ArrayList<>();
        }

        // Ομαδοποίηση ανά λέξη και καταμέτρηση με δημοφιλέστερα πρώτα (count DESC)
        String jpql = "SELECT s.keyword, COUNT(s) FROM SearchHistory s GROUP BY s.keyword ORDER BY COUNT(s) DESC";
        List<Object[]> results = em.createQuery(jpql).getResultList();
        
        // Υπολογισμος ποσοστού
        List<Object[]> finalResults = new java.util.ArrayList<>();
        for (Object[] row : results) {
            String keyword = (String) row[0];
            Long count = (Long) row[1];
            double percentage = (count.doubleValue() / totalSearches) * 100.0;
            String percentStr = String.format("%.1f%%", percentage);
            
            // πρόσθεση στοιχείων στη λίστα
            finalResults.add(new Object[]{keyword, count, percentStr});
        }
        
        return finalResults;
    }

    /**
     * Επιστρέφει το πλήθος των άρθρων ανά κατηγορία.
     * @return λίστα πινάκων με στοιχείο[0] = Κατηγορία [1] = πλήθος άρθρων και [2]=ποσοστό
     */
    public List<Object[]> getCategoryStatistics() {
        // 1. Βρες το ΣΥΝΟΛΟ των άρθρων
        Long totalArticles = (Long) em.createQuery("SELECT COUNT(a) FROM Article a").getSingleResult();
        
        if (totalArticles == null || totalArticles == 0) {
            return new java.util.ArrayList<>();
        }

        // Ομαδοποίηση ανά κατηγορία και καταμέτρηση με περισσότερα πρώτα (DESC)
        String jpql = "SELECT c.name, COUNT(a) FROM Article a JOIN a.categoryID c GROUP BY c.name ORDER BY COUNT(a) DESC";
        List<Object[]> results = em.createQuery(jpql).getResultList();
        
        // υπολογισμός ποσοστού
        List<Object[]> finalResults = new java.util.ArrayList<>();
        for (Object[] row : results) {
            String catName = (String) row[0];
            Long count = (Long) row[1];        
            double percentage = (count.doubleValue() / totalArticles) * 100.0;
            String percentStr = String.format("%.1f%%", percentage);
            // προσθήκη στοιχείνω στην λίστα
            finalResults.add(new Object[]{catName, count, percentStr});
        }
        
        return finalResults;
    }
    // Κλείσιμο σύνδεσης με τον τερματισμό
    public void close() {
        em.close();
    }
}
