package model;

public class User {

    private String username;
    private String hashedPassword;
    private int failedAttempts;
    private boolean blocked;

    private static final int MAX_FAILED_ATTEMPTS = 3;

    public User(String username, String hashedPassword) {
        this.username = username;
        this.hashedPassword = hashedPassword;
        this.failedAttempts = 0;
        this.blocked = false;
    }

    public String getUsername() {
        return username;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void increaseFailedAttempts() {
        this.failedAttempts++;
        if (this.failedAttempts >= MAX_FAILED_ATTEMPTS) {
            this.blocked = true;
        }
    }

    public void resetFailedAttempts() {
        this.failedAttempts = 0;
    }

    public void unblock() {
        this.blocked = false;
        this.failedAttempts = 0;
    }
}