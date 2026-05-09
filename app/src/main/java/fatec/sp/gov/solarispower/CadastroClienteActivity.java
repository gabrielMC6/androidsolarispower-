package fatec.sp.gov.solarispower;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class CadastroClienteActivity extends AppCompatActivity {

    EditText edtNome, edtEmail, edtSenha;
    MaterialButton btnCadastrar;
    ImageView btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_cliente);

        edtNome = findViewById(R.id.edtNome);
        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);
        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnVoltar = findViewById(R.id.btnVoltar);

        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> finish());
        }

        btnCadastrar.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String senha = edtSenha.getText().toString().trim();

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos obrigatórios", Toast.LENGTH_SHORT).show();
                return;
            }

            // Salva no SharedPreferences para o login funcionar
            SharedPreferences prefs = getSharedPreferences("usuarios", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("cliente_login", email);
            editor.putString("cliente_senha", senha);
            editor.putString("cliente_nome", nome);
            editor.apply();

            Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show();
            finish(); // Volta para a tela anterior (Login)
        });
    }
}
