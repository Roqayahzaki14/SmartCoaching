package smartcoaching.logic;

public interface UserFinder {
    /** Returns the user with this email, or null if there is none. */
    User findByEmail(String email) throws Exception;
}
