package Exceptions;

/**
 * Γίνεται throw όταν δεν έχουν επιστραφεί έγκυρα αποτελέσματα
 * για εμφάνιση
 */
public class NoResultsException extends Exception
{
    public NoResultsException(String message)
    {
        super(message);
    }
}
