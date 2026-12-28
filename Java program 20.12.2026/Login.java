class Login {
    String username;
    int attempts = 0;
    boolean locked = false;

    static int limit = 3;

    static {
        System.out.println("Security Policy Loaded");
    }

    Login(String username) {
        this.username = username;
    }

    void login(boolean correctPassword) {
        if (locked) {
            System.out.println(username + " Account Locked");
        }
        else if (correctPassword) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        }
        else {
            attempts++;
            System.out.println(username + " Wrong Password");

            if (attempts >= limit) {
                locked = true;
                System.out.println("Account Locked");
            }
        }
    }

    static boolean canLogin(Login u) {
        return !u.locked;
    }

    public static void main(String[] args) {
        Login u1 = new Login("Arun");
        Login u2 = new Login("Priya");
        Login u3 = new Login("Ravi");

        u1.login(true);

        u2.login(false);
        u2.login(false);

        u3.login(false);
        u3.login(false);
        u3.login(false);

        System.out.println("Can Arun Login: " + canLogin(u1));
        System.out.println("Can Priya Login: " + canLogin(u2));
        System.out.println("Can Ravi Login: " + canLogin(u3));
    }
}