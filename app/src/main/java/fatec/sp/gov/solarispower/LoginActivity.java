package fatec.sp.gov.solarispower;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edtLogin, edtSenha;
    Button btnEntrar;
    TextView txtCadastroCliente, txtCadastroEmpresa;
    LinearLayout btnCarrinho;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtLogin = findViewById(R.id.edtLogin);
        edtSenha = findViewById(R.id.edtSenha);
        btnEntrar = findViewById(R.id.btnEntrar);
        btnCarrinho = findViewById(R.id.btnCarrinho);

        txtCadastroCliente = findViewById(R.id.txtCadastroCliente);
        txtCadastroEmpresa = findViewById(R.id.txtCadastroEmpresa);

        // ================= LOGIN =================
        btnEntrar.setOnClickListener(v -> {

            String email = edtLogin.getText().toString();
            String senha = edtSenha.getText().toString();

            SharedPreferences prefs = getSharedPreferences("usuarios", MODE_PRIVATE);

            String clienteEmail = prefs.getString("cliente_login", "");
            String clienteSenha = prefs.getString("cliente_senha", "");

            String empresaEmail = prefs.getString("empresa_login", "");
            String empresaSenha = prefs.getString("empresa_senha", "");

            // Cliente
            if (email.equals(clienteEmail) && senha.equals(clienteSenha)) {
                Toast.makeText(this, "Login Cliente OK", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                return;
            }

            // Empresa
            if (email.equals(empresaEmail) && senha.equals(empresaSenha)) {
                Toast.makeText(this, "Login Empresa OK", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                return;
            }

            // Erro
            edtSenha.setError("Email ou senha inválidos");
        });

        // ================= CADASTROS =================
        txtCadastroCliente.setOnClickListener(v ->
                startActivity(new Intent(this, CadastroClienteActivity.class))
        );

        txtCadastroEmpresa.setOnClickListener(v ->
                startActivity(new Intent(this, CadastroEmpresaActivity.class))
        );
        TextView txtEsqueceuSenha = findViewById(R.id.txtEsqueceuSenha);

        txtEsqueceuSenha.setOnClickListener(v -> {
            startActivity(new Intent(this, RecuperarSenhaActivity.class));
        });

        btnCarrinho.setOnClickListener(v -> {
            startActivity(new Intent(this, CarrinhoActivity.class));
        });
    }
}