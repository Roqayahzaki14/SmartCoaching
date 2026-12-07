package smartcoaching.logic;

public class LoginService {
    private final UserFinder finder;

    public LoginService(UserFinder finder) {
        this.finder = finder;
    }

    public static class Result {
        public final boolean success;
        public final String message;
        public final User user;
        public Result(boolean success, String message, User user) {
            this.success = success; this.message = message; this.user = user;
        }
    }

    public Result login(String email, String password) {
        if (email == null || email.isBlank() || password == null || password.isEmpty()) {
            return new Result(false, "Please enter your email and password.", null);
        }
        if (!email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            return new Result(false, "Please enter a valid email address.", null);
        }
        try {
            User u = finder.findByEmail(email.trim());
            if (u == null || !PasswordUtil.verify(password, u.getPasswordHash())) {
                return new Result(false, "Incorrect email or password.", null);
            }
            return new Result(true, "Login successful.", u);
        } catch (Exception e) {
            return new Result(false, "Cannot reach the database. Please try again.", null);
        }
    }
}