 
package smartcoaching.logic;

/**
 *
 * @author roqayahzaki
 */
public class Session {
        private static User currentUser;
    public static void setUser(User u) { currentUser = u; }
    public static User getUser()       { return currentUser; }
}
