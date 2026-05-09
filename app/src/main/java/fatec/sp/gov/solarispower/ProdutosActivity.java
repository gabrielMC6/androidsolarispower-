package fatec.sp.gov.solarispower;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ProdutosActivity extends AppCompatActivity {

    LinearLayout btnHome, btnSobre, btnCarrinho, btnCategorias;
    ImageView btnPerfil, btnVoltar;
    RecyclerView recyclerProdutos;
    ProductManager productManager;
    CartManager cartManager;
    ProductAdapter adapter;
    FloatingActionButton fabAddProduct;
    SearchView searchProdutos;
    List<Product> allProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_produtos);

        productManager = new ProductManager(this);
        cartManager = new CartManager(this);

        btnHome = findViewById(R.id.btnHome);
        btnCarrinho = findViewById(R.id.btnCarrinho);
        btnSobre = findViewById(R.id.btnSobre);
        btnCategorias = findViewById(R.id.btnCategorias);
        btnPerfil = findViewById(R.id.btnPerfil);
        btnVoltar = findViewById(R.id.btnVoltar);
        recyclerProdutos = findViewById(R.id.recyclerProdutos);
        fabAddProduct = findViewById(R.id.fabAddProduct);
        searchProdutos = findViewById(R.id.searchProdutos);

        recyclerProdutos.setLayoutManager(new LinearLayoutManager(this));
        loadProducts();

        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> finish());
        }

        searchProdutos.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return false;
            }
        });

        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        btnCarrinho.setOnClickListener(v -> {
            startActivity(new Intent(this, CarrinhoActivity.class));
        });

        btnSobre.setOnClickListener(v -> {
            startActivity(new Intent(this, SobreNosActivity.class));
        });

        btnCategorias.setOnClickListener(v -> {
            recyclerProdutos.smoothScrollToPosition(0);
            Toast.makeText(this, "Você já está em Produtos", Toast.LENGTH_SHORT).show();
        });

        btnPerfil.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
        });

        fabAddProduct.setOnClickListener(v -> {
            startActivity(new Intent(this, CadastroProdutosActivity.class));
        });
    }

    private void filter(String text) {
        List<Product> filteredList = new ArrayList<>();
        for (Product item : allProducts) {
            if (item.getName().toLowerCase().contains(text.toLowerCase()) || 
                item.getCategory().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        adapter.updateList(filteredList);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }

    private void loadProducts() {
        allProducts = productManager.loadProducts();
        if (allProducts.isEmpty()) {
            // Restaurando os 7 produtos base originais
            allProducts.add(new Product("Kit Solar Econômico", "Kits", 1299.00, 10, "Painel fotovoltaico compacto ideal para pequenas residências.", R.drawable.kit_solar_1));
            allProducts.add(new Product("Kit Solar Intermediário", "Kits", 2499.00, 5, "Equilíbrio perfeito entre custo e geração de energia.", R.drawable.kit_solar_2));
            allProducts.add(new Product("Kit Solar Avançado", "Kits", 3999.00, 3, "Alta performance para grandes demandas energéticas.", R.drawable.kit_solar_3));
            allProducts.add(new Product("Kit Solar Completo Off-Grid", "Kits", 5500.00, 2, "Independência total da rede elétrica com baterias.", R.drawable.kit_solar_4));
            allProducts.add(new Product("Kit Solar Premium Plus", "Kits", 7999.00, 1, "O que há de melhor em tecnologia fotovoltaica.", R.drawable.kit_solar_5));
            allProducts.add(new Product("Kit Solar Rural", "Kits", 3200.00, 4, "Desenvolvido especialmente para áreas isoladas.", R.drawable.kit_solar_6));
            allProducts.add(new Product("Kit Solar Industrial", "Kits", 15000.00, 1, "Solução robusta para empresas e indústrias.", R.drawable.kit_solar_7));
            allProducts.add(new Product("Bateria Solar Estacionária", "Acessórios", 1200.00, 20, "Armazenamento eficiente para seu sistema solar.", R.drawable.bateria_solar));
            
            productManager.saveProducts(allProducts);
        }
        
        adapter = new ProductAdapter(allProducts, product -> {
            cartManager.addToCart(product);
            Toast.makeText(this, product.getName() + " adicionado ao carrinho", Toast.LENGTH_SHORT).show();
        }, product -> {
            Intent intent = new Intent(this, ProductDetailsActivity.class);
            intent.putExtra("product", product);
            startActivity(intent);
        });
        recyclerProdutos.setAdapter(adapter);
    }
}
