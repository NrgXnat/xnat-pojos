package org.nrg.xnat.pojo;

public class XnatUser {

    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    private boolean verified;
    private boolean enabled;
    private boolean admin;

    public XnatUser(String username) {
        this.username = username;
    }

    public XnatUser() {}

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public XnatUser username(String username) {
        setUsername(username);
        return this;
    }

    public XnatUser password(String password) {
        setPassword(password);
        return this;
    }

    public XnatUser email(String email) {
        setEmail(email);
        return this;
    }

    public XnatUser firstName(String firstName) {
        setFirstName(firstName);
        return this;
    }

    public XnatUser lastName(String lastName) {
        setLastName(lastName);
        return this;
    }

    public XnatUser verified(boolean verified) {
        setVerified(verified);
        return this;
    }

    public XnatUser enabled(boolean enabled) {
        setEnabled(enabled);
        return this;
    }

    public XnatUser admin(boolean admin) {
        setAdmin(admin);
        return this;
    }

}
