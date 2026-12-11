package smartcoaching.logic;

public class LoginServiceTest {
    public static void main(String[] args) {
        User fake = new User(1, "Test Coach", "coach@test.com",
                PasswordUtil.hash("Test1234"), "COACH");
        LoginService service = new LoginService(
                email -> email.equals("coach@test.com") ? fake : null);

        check("correct login", service.login("coach@test.com", "Test1234").success, true);
        check("wrong password", service.login("coach@test.com", "wrong").success, false);
        check("unknown email", service.login("x@test.com", "Test1234").success, false);
        check("empty fields", service.login("", "").success, false);
        check("bad email format", service.login("abc", "Test1234").success, false);
    }
    static void check(String name, boolean actual, boolean expected) {
        System.out.println((actual == expected ? "PASS: " : "FAIL: ") + name);
    }
}
