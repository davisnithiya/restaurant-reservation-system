package com.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private UserDTO user;
    private String message;

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public UserDTO getUser() { return user; }
    public void setUser(UserDTO user) { this.user = user; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public static LoginResponseBuilder builder() {
        return new LoginResponseBuilder();
    }

    public static class LoginResponseBuilder {
        private String token;
        private UserDTO user;
        private String message;

        public LoginResponseBuilder token(String token) { this.token = token; return this; }
        public LoginResponseBuilder user(UserDTO user) { this.user = user; return this; }
        public LoginResponseBuilder message(String message) { this.message = message; return this; }

        public LoginResponse build() {
            LoginResponse response = new LoginResponse();
            response.setToken(token);
            response.setUser(user);
            response.setMessage(message);
            return response;
        }
    }
}
