package fatec.sp.gov.solarispower;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    public interface OnCartUpdateListener {
        void onCartUpdated();
    }

    private List<CartItem> cartItems;
    private CartManager cartManager;
    private OnCartUpdateListener listener;

    public CartAdapter(List<CartItem> cartItems, CartManager cartManager, OnCartUpdateListener listener) {
        this.cartItems = cartItems;
        this.cartManager = cartManager;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cart_item, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem cartItem = cartItems.get(position);
        Product product = cartItem.getProduct();
        holder.imgCartProduct.setImageResource(product.getImageRes());
        holder.txtCartName.setText(product.getName());
        holder.txtCartDescription.setText(product.getDescription());
        holder.txtCartPrice.setText(formatPrice(product.getPrice()));
        holder.txtCartQuantity.setText(String.valueOf(cartItem.getQuantity()));
        holder.txtCartSubtotal.setText(formatPrice(product.getPrice() * cartItem.getQuantity()));

        holder.btnCartMinus.setOnClickListener(v -> {
            int quantity = cartItem.getQuantity();
            if (quantity > 1) {
                cartItem.setQuantity(quantity - 1);
                cartManager.updateQuantity(product, cartItem.getQuantity());
                notifyItemChanged(position);
                if (listener != null) listener.onCartUpdated();
            }
        });

        holder.btnCartPlus.setOnClickListener(v -> {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
            cartManager.updateQuantity(product, cartItem.getQuantity());
            notifyItemChanged(position);
            if (listener != null) listener.onCartUpdated();
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    private String formatPrice(double value) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return formatter.format(value);
    }

    static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCartProduct;
        TextView txtCartName;
        TextView txtCartPrice;
        TextView txtCartDescription;
        TextView btnCartMinus;
        TextView txtCartQuantity;
        TextView btnCartPlus;
        TextView txtCartSubtotal;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCartProduct = itemView.findViewById(R.id.imgCartProduct);
            txtCartName = itemView.findViewById(R.id.txtCartName);
            txtCartPrice = itemView.findViewById(R.id.txtCartPrice);
            txtCartDescription = itemView.findViewById(R.id.txtCartDescription);
            btnCartMinus = itemView.findViewById(R.id.btnCartMinus);
            txtCartQuantity = itemView.findViewById(R.id.txtCartQuantity);
            btnCartPlus = itemView.findViewById(R.id.btnCartPlus);
            txtCartSubtotal = itemView.findViewById(R.id.txtCartSubtotal);
        }
    }
}