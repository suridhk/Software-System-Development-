package Lab4;


/**
 * Custom exception thrown when an invalid menu option is selected.
 *
 * @author Student
 */
public class InvalidOptionException extends Exception {

    /**
     * Creates an exception with a specified error message.
     *
     * @param message the error message
     */
    public InvalidOptionException(String message) {

        // Pass the message to the parent Exception class.
        super(message);
    }
}
