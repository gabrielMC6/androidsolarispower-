package fatec.sp.gov.solarispower;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CarrinhoActivity extends AppCompatActivity {

    private RecyclerView recyclerCart;
    private TextView txtCarrinhoStatus;
    private TextView txtCarrinhoSubtotal;
    private TextView txtCarrinhoTotal;
    private MaterialButton btnFinalizarCompra;
    private LinearLayout btnHome;
    private LinearLayout btnCategorias;
    private LinearLayout btnCarrinhoBottom;
    private LinearLayout btnSobreBottom;
    private ImageView btnVoltar;
    private CartManager cartManager;
    private CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrinho);

        cartManager = new CartManager(this);

        recyclerCart = findViewById(R.id.recyclerCart);
        txtCarrinhoStatus = findViewById(R.id.txtCarrinhoStatus);
        txtCarrinhoSubtotal = findViewById(R.id.txtCarrinhoSubtotal);
        txtCarrinhoTotal = findViewById(R.id.txtCarrinhoTotal);
        btnFinalizarCompra = findViewById(R.id.btnFinalizarCompra);
        btnHome = findViewById(R.id.btnHome);
        btnCategorias = findViewById(R.id.btnCategorias);
        btnCarrinhoBottom = findViewById(R.id.btnCarrinho);
        btnSobreBottom = findViewById(R.id.btnSobre);
        btnVoltar = findViewById(R.id.btnVoltar);

        recyclerCart.setLayoutManager(new LinearLayoutManager(this));

        loadCart();

        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> finish());
        }

        btnFinalizarCompra.setOnClickListener(v -> {
            Intent intent = new Intent(this, CheckoutActivity.class);
            startActivity(intent);
        });

        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
        btnCategorias.setOnClickListener(v -> {
            startActivity(new Intent(this, ProdutosActivity.class));
            finish();
        });
        btnSobreBottom.setOnClickListener(v -> {
            startActivity(new Intent(this, SobreNosActivity.class));
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCart(); 
    }

    private void loadCart() {
        List<CartItem> cartItems = cartManager.loadCart();
        if (cartItems.isEmpty()) {
            txtCarrinhoStatus.setText("Carrinho vazio. Adicione produtos para continuar.");
            btnFinalizarCompra.setEnabled(false);
        } else {
            txtCarrinhoStatus.setText(cartItems.size() + " produto(s) no carrinho");
            btnFinalizarCompra.setEnabled(true);
        }

        adapter = new CartAdapter(cartItems, cartManager, this::refreshSummary);
        recyclerCart.setAdapter(adapter);

        refreshSummary();
    }

    private void refreshSummary() {
        double subtotal = 0; 
        for (CartItem item : cartManager.loadCart()) {
            subtotal += item.getQuantity() * item.getProduct().getPrice();
        }
        txtCarrinhoSubtotal.setText("Subtotal: " + formatPrice(subtotal));
        txtCarrinhoTotal.setText("Total: " + formatPrice(subtotal));
    }

    private String formatPrice(double value) { 
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return formatter.format(value);
    }
}
