package telegram.messager.backend.application.dto.usuario;

import io.swagger.v3.oas.annotations.media.Schema;

public class UsuarioLoginToken {

    @Schema(description = "Email do usuario", example = "mariaclara@bolos.com")
    private String email;
    @Schema(description = "senha do usuario", example = "#Nocellibolos23")
    private String senha;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
