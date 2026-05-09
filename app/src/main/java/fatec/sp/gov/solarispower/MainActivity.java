package fatec.sp.gov.solarispower;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    ImageView btnLogin;
    MaterialButton btnVerProdutos;
    LinearLayout btnHome, btnCategorias, btnSobre, btnCarrinho;
    LinearLayout itemDestaque1, itemDestaque2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== COMPONENTES DO TOPO =====
        btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> startActivity(new Intent(this, LoginActivity.class)));

        btnVerProdutos = findViewById(R.id.btnVerProdutos);
        btnVerProdutos.setOnClickListener(v -> startActivity(new Intent(this, ProdutosActivity.class)));

        // ===== ITENS EM DESTAQUE =====
        itemDestaque1 = findViewById(R.id.itemDestaque1);
        itemDestaque2 = findViewById(R.id.itemDestaque2);

        itemDestaque1.setOnClickListener(v -> openProductDetails("Kit Solar Básico", 1299.00, R.drawable.kit_solar_1));
        itemDestaque2.setOnClickListener(v -> openProductDetails("Kit Solar Intermediário", 2499.00, R.drawable.kit_solar_2));

        // ===== MENU INFERIOR =====
        btnHome = findViewById(R.id.btnHome);
        btnCategorias = findViewById(R.id.btnCategorias);
        btnCarrinho = findViewById(R.id.btnCarrinho);
        btnSobre = findViewById(R.id.btnSobre);

        btnHome.setOnClickListener(v -> {
            // Já está na Home
        });

        btnCategorias.setOnClickListener(v -> startActivity(new Intent(this, ProdutosActivity.class)));
        btnCarrinho.setOnClickListener(v -> startActivity(new Intent(this, CarrinhoActivity.class)));
        btnSobre.setOnClickListener(v -> startActivity(new Intent(this, SobreActivity.class)));
    }

    private void openProductDetails(String name, double price, int img) {
        Product p = new Product(name, "Kits", price, 1, "Produto em destaque na Solaris Power.", img);
        Intent intent = new Intent(this, ProductDetailsActivity.class);
        intent.putExtra("product", p);
        startActivity(intent);
    }
}
