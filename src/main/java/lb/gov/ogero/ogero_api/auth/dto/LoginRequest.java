package lb.gov.ogero.ogero_api.auth.dto;

public class LoginRequest {
    public String username;
    public String password;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
