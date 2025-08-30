package com.example.exemplointentexplecita;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.exemplointentexplecita.model.Usuario;

public class MainActivity extends AppCompatActivity {

    EditText edtLogin, edtSenha;
    Button btnAutenticar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtLogin=(EditText) findViewById(R.id.txtLogin);
        edtSenha=(EditText) findViewById(R.id.txtSenha);
        btnAutenticar=(Button) findViewById(R.id.cmdAutenticar);
        btnAutenticar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencao = new Intent(MainActivity.this, SegundaActivity.class); //aqui eu estou chamando a segunda tela: saia da activity atual (ma8in) e vá para a SEgundaActivity
                //String loginDigitado, senhaDigitada;
                //loginDigitado = edtLogin.getText().toString();
                //senhaDigitada = edtSenha.getText().toString();
                Usuario usuario = new Usuario();
                usuario.setLoginUsuario(edtLogin.getText().toString());
                usuario.setLoginSenha(edtSenha.getText().toString());
                intencao.putExtra("objetoUsuario", usuario);
                //intencao.putExtra("login", loginDigitado);
                //intencao.putExtra("senha", senhaDigitada);
                startActivity(intencao);
            }
        });
    }
}