package fatec.sp.gov.solarispower;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

public class ProductDetailsActivity extends AppCompatActivity {

    private ImageView imgProduct, btnVoltar;
    private TextView txtProductName;
    private TextView txtProductCategory;
    private TextView txtProductPrice;
    private TextView txtProductDescription;
    private Button btnAddToCart;
    private CartManager cartManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        imgProduct = findViewById(R.id.imgProductDetail);
        txtProductName = findViewById(R.id.txtProductNameDetail);
        txtProductCategory = findViewById(R.id.txtProductCategoryDetail);
        txtProductPrice = findViewById(R.id.txtProductPriceDetail);
        txtProductDescription = findViewById(R.id.txtProductDescriptionDetail);
        btnAddToCart = findViewById(R.id.btnAddToCartDetail);
        btnVoltar = findViewById(R.id.btnVoltar);
        
        cartManager = new CartManager(this);

        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> finish());
        }

        Intent intent = getIntent();
        final Product product;
        if (intent != null && intent.hasExtra("product")) {
            product = (Product) intent.getSerializableExtra("product");
        } else {
            product = null;
        }

        if (product != null) {
            imgProduct.setImageResource(product.getImageRes());
            txtProductName.setText(product.getName());
            txtProductCategory.setText(product.getCategory());
            txtProductPrice.setText(formatPrice(product.getPrice()));
            txtProductDescription.setText(product.getDescription());

            btnAddToCart.setOnClickListener(v -> {
                cartManager.addToCart(product);
                Toast.makeText(this, product.getName() + " adicionado ao carrinho", Toast.LENGTH_SHORT).show();
            });
        } else {
            Toast.makeText(this, "Produto não encontrado", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private String formatPrice(double value) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return formatter.format(value);
    }
}
