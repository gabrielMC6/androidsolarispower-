package fatec.sp.gov.solarispower;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class RecuperarSenhaActivity extends AppCompatActivity {

    EditText edtEmail;
    Button btnRecuperar;
    ImageView btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recuperar_senha);

        // ================= IDs =================
        edtEmail = findViewById(R.id.edtEmailRecuperar);
        btnRecuperar = findViewById(R.id.btnRecuperar);
        btnVoltar = findViewById(R.id.btnVoltar);

        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> finish());
        }

        // ================= BOTÃO =================
        btnRecuperar.setOnClickListener(v -> {

            String email = edtEmail.getText().toString().trim();

            // 🔥 validação
            if (email.isEmpty()) {
                edtEmail.setError("Digite o email");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.setError("Email inválido");
                return;
            }

            SharedPreferences prefs = getSharedPreferences("usuarios", MODE_PRIVATE);

            String emailCliente = prefs.getString("cliente_login", "");
            String senhaCliente = prefs.getString("cliente_senha", "");

            String emailEmpresa = prefs.getString("empresa_login", "");
            String senhaEmpresa = prefs.getString("empresa_senha", "");

            // ================= VERIFICA =================
            if (email.equals(emailCliente)) {
                Toast.makeText(this, "Sua senha é: " + senhaCliente, Toast.LENGTH_LONG).show();
                finish(); // Volta para o login após mostrar a senha
            }
            else if (email.equals(emailEmpresa)) {
                Toast.makeText(this, "Sua senha é: " + senhaEmpresa, Toast.LENGTH_LONG).show();
                finish(); // Volta para o login após mostrar a senha
            }
            else {
                Toast.makeText(this, "Email não encontrado em nosso sistema", Toast.LENGTH_SHORT).show();
            }
        });
    }
}