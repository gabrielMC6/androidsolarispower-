package fatec.sp.gov.solarispower;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CadastroEmpresaActivity extends AppCompatActivity {

    EditText edtEmail, edtSenha, edtCep, edtRua, edtBairro, edtCidade, edtEstado;
    MaterialButton btnSalvar, btnBuscarCep;
    ProgressBar progressCep;
    LinearLayout btnHome, btnCategorias, btnCarrinho, btnSobre;
    ImageView btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_empresa);

        // Inicialização dos campos com os IDs corretos do XML
        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);
        edtCep = findViewById(R.id.edtCep);
        edtRua = findViewById(R.id.edtRua);
        edtBairro = findViewById(R.id.edtBairro);
        edtCidade = findViewById(R.id.edtCidade);
        edtEstado = findViewById(R.id.edtEstado);
        
        btnSalvar = findViewById(R.id.btnCadastrarEmpresa);
        btnBuscarCep = findViewById(R.id.btnBuscarCep);
        progressCep = findViewById(R.id.progressCep);

        // Botão Voltar
        btnVoltar = findViewById(R.id.btnVoltar);
        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> finish());
        }

        // Menu Inferior
        btnHome = findViewById(R.id.btnHome);
        btnCategorias = findViewById(R.id.btnCategorias);
        btnCarrinho = findViewById(R.id.btnCarrinho);
        btnSobre = findViewById(R.id.btnSobre);

        // Lógica do CEP (Máscara e Busca)
        setupCepLogic();

        // Configuração dos cliques do menu
        if (btnHome != null) btnHome.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
        if (btnCategorias != null) btnCategorias.setOnClickListener(v -> {
            startActivity(new Intent(this, ProdutosActivity.class));
            finish();
        });
        if (btnCarrinho != null) btnCarrinho.setOnClickListener(v -> {
            startActivity(new Intent(this, CarrinhoActivity.class));
            finish();
        });
        if (btnSobre != null) btnSobre.setOnClickListener(v -> {
            startActivity(new Intent(this, SobreNosActivity.class));
            finish();
        });

        // Salvar Cadastro
        btnSalvar.setOnClickListener(v -> {
            String email = edtEmail.getText().toString().trim();
            String senha = edtSenha.getText().toString().trim();

            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Email e Senha são obrigatórios", Toast.LENGTH_SHORT).show();
                return;
            }

            // Salva para permitir o login
            SharedPreferences prefs = getSharedPreferences("usuarios", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("empresa_login", email);
            editor.putString("empresa_senha", senha);
            editor.apply();

            Toast.makeText(this, "Empresa cadastrada com sucesso!", Toast.LENGTH_SHORT).show();
            finish(); // Volta para a tela de Login
        });
    }

    private void setupCepLogic() {
        edtCep.addTextChangedListener(new TextWatcher() {
            boolean isUpdating;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (isUpdating) return;
                String str = s.toString().replaceAll("[^\\d]", "");
                if (str.length() > 5) str = str.substring(0, 5) + "-" + str.substring(5);
                isUpdating = true;
                edtCep.setText(str);
                edtCep.setSelection(str.length());
                isUpdating = false;
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnBuscarCep.setOnClickListener(v -> {
            String cep = edtCep.getText().toString().replace("-", "");
            if (cep.length() == 8) buscarCep(cep);
            else edtCep.setError("CEP inválido");
        });
    }

    private void buscarCep(String cep) {
        progressCep.setVisibility(View.VISIBLE);
        new Thread(() -> {
            try {
                URL url = new URL("https://viacep.com.br/ws/" + cep + "/json/");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder json = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) json.append(line);
                JSONObject obj = new JSONObject(json.toString());

                runOnUiThread(() -> {
                    progressCep.setVisibility(View.GONE);
                    try {
                        if (!obj.has("erro")) {
                            edtRua.setText(obj.getString("logradouro"));
                            edtBairro.setText(obj.getString("bairro"));
                            edtCidade.setText(obj.getString("localidade"));
                            edtEstado.setText(obj.getString("uf"));
                        } else {
                            edtCep.setError("CEP não encontrado");
                        }
                    } catch (Exception e) { e.printStackTrace(); }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    progressCep.setVisibility(View.GONE);
                    Toast.makeText(this, "Erro ao buscar CEP", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }
}
