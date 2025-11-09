package lb.gov.ogero.ogero_api.auth.dto;

public class AuthResponse {
    private final String token;
    public AuthResponse(String token) { this.token = token; }

    public AuthResponse(Long id, String username, String token) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    public String getToken() { return token; }
}

