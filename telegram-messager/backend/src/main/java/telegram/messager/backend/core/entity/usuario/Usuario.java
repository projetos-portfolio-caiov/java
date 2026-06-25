package telegram.messager.backend.core.entity.usuario;

import telegram.messager.backend.core.entity.usuario.valueObjects.Email;
import telegram.messager.backend.core.entity.usuario.valueObjects.Password;
import telegram.messager.backend.core.entity.usuario.valueObjects.Token;

public class Usuario {

    private Integer userId;
    private Email email;
    private Password password;
    private Token token;

    public Usuario(Email email, Password password) {
        this.email = email;
        this.password = password;
    }

    public static Usuario build(
            String email,
            String password
    ) {
        Email emailAux = Email.build(email);
        Password passwordAux = Password.build(password);
        return new Usuario(emailAux, passwordAux);
    }

    public static Usuario rebuild() {
        return null;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Email getEmail() {
        return email;
    }

    public void setEmail(Email email) {
        this.email = email;
    }

    public Password getPassword() {
        return password;
    }

    public void setPassword(Password password) {
        this.password = password;
    }

    public Token getToken() {
        return token;
    }

    public void setTokenFromString(String token) {
        this.token = Token.build(token);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "userId='" + userId + '\'' +
                ", email=" + email +
                ", password=" + password +
                ", token=" + token +
                '}';
    }
}
