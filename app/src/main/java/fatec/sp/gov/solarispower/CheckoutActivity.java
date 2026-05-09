package fatec.sp.gov.solarispower;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.text.NumberFormat;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {

    private TextView txtCheckoutTotal;
    private MaterialButton btnConfirmarPedido;
    private ImageView btnVoltar;
    private CartManager cartManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        cartManager = new CartManager(this);
        txtCheckoutTotal = findViewById(R.id.txtCheckoutTotal);
        btnConfirmarPedido = findViewById(R.id.btnConfirmarPedido);
        btnVoltar = findViewById(R.id.btnVoltar);

        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> finish());
        }

        calculateTotal();

        btnConfirmarPedido.setOnClickListener(v -> {
            cartManager.clearCart();
            Toast.makeText(this, "Pedido realizado com sucesso!", Toast.LENGTH_LONG).show();
            finish();
        });
    }

    private void calculateTotal() {
        double total = 0;
        for (CartItem item : cartManager.loadCart()) {
            total += item.getQuantity() * item.getProduct().getPrice();
        }
        txtCheckoutTotal.setText("Total a pagar: " + formatPrice(total));
    }

    private String formatPrice(double value) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return formatter.format(value);
    }
}
