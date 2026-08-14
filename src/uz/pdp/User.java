package uz.pdp;

import java.io.Serializable;
import java.util.UUID;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private UUID uuid;
    private String fullName;
    private String username;
    private String password;
    private String dateTime;

    public User(UUID uuid, String fullName, String username, String password) {
        this.uuid = uuid;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.dateTime = "";
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return "%s, %s, %s, %s, %s".formatted(uuid, fullName, username, password, dateTime);
    }
}

