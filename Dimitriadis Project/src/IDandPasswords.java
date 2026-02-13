import java.util.*;

/**
 * The IDandPasswords class stores a set of predefined user credentials (userID and password pairs).
 * It provides access to the login information.
 */

//This code was taken from class but there are no modifications.
public class IDandPasswords {
    HashMap<String, String> logininfo = new HashMap<>();

    /**
     * Constructs the IDandPasswords object and initializes predefined login credentials.
     */
    IDandPasswords() {
        logininfo.put("user1", "p1");
        logininfo.put("user2", "p2");
        logininfo.put("user3", "p3");
    }

    /**
     * Returns the login information stored in the class.
     *
     * @return A HashMap containing userID-password pairs.
     */
    public HashMap getLogininfo() {
        return logininfo;
    }
}
