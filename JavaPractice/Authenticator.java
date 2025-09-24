
public class Authenticator {
    public static void main(String[] args) {
        Login login = (username, password) -> 
            "admin".equals(username) && "1234".equals(password);

        System.out.println("Login success: " + login.authenticate("admin", "1234"));
        System.out.println("Login failed: " + login.authenticate("user", "pass"));
    }

    @FunctionalInterface
    interface Login {
        boolean authenticate(String username, String password);
    }
}
