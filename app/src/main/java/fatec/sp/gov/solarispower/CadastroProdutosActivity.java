package fatec.sp.gov.solarispower;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class CadastroProdutosActivity extends AppCompatActivity {

    MaterialButton btnSalvarProduto, btnEscolherImagem;
    EditText edtProdutoNome, edtProdutoCategoria, edtProdutoPreco, edtProdutoQuantidade, edtProdutoDescricao;
    ImageView imgProdutoPreview, btnPerfilTopo;
    LinearLayout btnHome, btnCategorias, btnCarrinho, btnSobre;
    ProductManager productManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_produtos);

        productManager = new ProductManager(this);

        // Inicialização dos campos de entrada
        btnSalvarProduto = findViewById(R.id.btnSalvarProduto);
        btnEscolherImagem = findViewById(R.id.btnEscolherImagem);
        edtProdutoNome = findViewById(R.id.edtProdutoNome);
        edtProdutoCategoria = findViewById(R.id.edtProdutoCategoria);
        edtProdutoPreco = findViewById(R.id.edtProdutoPreco);
        edtProdutoQuantidade = findViewById(R.id.edtProdutoQuantidade);
        edtProdutoDescricao = findViewById(R.id.edtProdutoDescricao);
        imgProdutoPreview = findViewById(R.id.imgProdutoPreview);

        // Inicialização do Header e Menu Inferior
        btnPerfilTopo = findViewById(R.id.btnPerfilTopo);
        btnHome = findViewById(R.id.btnHome);
        btnCategorias = findViewById(R.id.btnCategorias);
        btnCarrinho = findViewById(R.id.btnCarrinho);
        btnSobre = findViewById(R.id.btnSobre);

        // Cliques dos botões principais
        btnSalvarProduto.setOnClickListener(v -> salvarProduto());

        btnEscolherImagem.setOnClickListener(v ->
                Toast.makeText(this, "Seleção de imagem não implementada ainda", Toast.LENGTH_SHORT).show());

        // Cliques do Menu e Perfil
        btnPerfilTopo.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
        });

        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        btnCategorias.setOnClickListener(v -> {
            startActivity(new Intent(this, ProdutosActivity.class));
            finish();
        });

        btnCarrinho.setOnClickListener(v -> {
            startActivity(new Intent(this, CarrinhoActivity.class));
            finish();
        });

        btnSobre.setOnClickListener(v -> {
            startActivity(new Intent(this, SobreActivity.class));
            finish();
        });
    }

    private void salvarProduto() {
        String nome = edtProdutoNome.getText().toString().trim();
        String categoria = edtProdutoCategoria.getText().toString().trim();
        String precoStr = edtProdutoPreco.getText().toString().trim();
        String quantidadeStr = edtProdutoQuantidade.getText().toString().trim();
        String descricao = edtProdutoDescricao.getText().toString().trim();

        if (nome.isEmpty() || categoria.isEmpty() || precoStr.isEmpty() || quantidadeStr.isEmpty() || descricao.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double preco = Double.parseDouble(precoStr);
            int quantidade = Integer.parseInt(quantidadeStr);

            // Criar e salvar o produto
            Product product = new Product(nome, categoria, preco, quantidade, descricao, R.drawable.kit_solar_1);
            productManager.addProduct(product);

            Toast.makeText(this, "Produto salvo com sucesso!", Toast.LENGTH_SHORT).show();

            // Volta para a tela de produtos para ver o item cadastrado
            Intent intent = new Intent(this, ProdutosActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Preço e quantidade devem ser números válidos", Toast.LENGTH_SHORT).show();
        }
    }
}
