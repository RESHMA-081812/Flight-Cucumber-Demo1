package model;

public class User 

{
    private String username;
    private String password;
    private boolean newUser;
    private boolean loggedIn;
    private String email;

    public User() {}

    public User(String username, String password, String email, boolean newUser) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.newUser = newUser;
        this.loggedIn = false;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isNewUser() { return newUser; }
    public void setNewUser(boolean newUser) { this.newUser = newUser; }

    public boolean isLoggedIn() { return loggedIn; }
    public void setLoggedIn(boolean loggedIn) { this.loggedIn = loggedIn; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}



