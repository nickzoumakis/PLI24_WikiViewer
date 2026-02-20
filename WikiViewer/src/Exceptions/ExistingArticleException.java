package Exceptions;

/**
 * Γίνεται τhrow από τον dbmanager όταν ο χρήστης προσπαθήσει να αποθηκεύσει
 * άρθρο που υπάρχει ήδη στη ΒΔ
 */
public class ExistingArticleException extends Exception
{
    public ExistingArticleException(String message)
    {
        super(message);
    }
}
