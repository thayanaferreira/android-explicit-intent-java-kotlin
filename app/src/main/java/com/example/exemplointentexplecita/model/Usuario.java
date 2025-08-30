package com.example.exemplointentexplecita.model;

import java.io.Serializable;

public class Usuario implements Serializable {

    private String loginUsuario;
    private String loginSenha;

    public String getLoginUsuario() {
        return loginUsuario;
    }

    public void setLoginUsuario(String loginUsuario) {
        this.loginUsuario = loginUsuario;
    }

    public String getLoginSenha() {
        return loginSenha;
    }

    public void setLoginSenha(String loginSenha) {
        this.loginSenha = loginSenha;
    }
}
