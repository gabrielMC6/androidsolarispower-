package fatec.sp.gov.solarispower;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private List<Product> productList;
    private OnAddToCartListener listener;
    private OnProductClickListener clickListener;

    public interface OnAddToCartListener {
        void onAddToCart(Product product);
    }

    public interface OnProductClickListener {
        void onProductClick(Product product);
    }

    public ProductAdapter(List<Product> productList, OnAddToCartListener listener, OnProductClickListener clickListener) {
        this.productList = productList;
        this.listener = listener;
        this.clickListener = clickListener;
    }

    public void updateList(List<Product> newList) {
        this.productList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_produto, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        
        holder.imgProduto.setImageResource(product.getImageRes());
        holder.txtNome.setText(product.getName());
        holder.txtPreco.setText(formatPrice(product.getPrice()));
        
        holder.btnAdicionarAoCarrinho.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAddToCart(product);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onProductClick(product);
            }
        });

        holder.btnAumentar.setOnClickListener(v -> {
            int qtd = Integer.parseInt(holder.txtQuantidade.getText().toString());
            holder.txtQuantidade.setText(String.valueOf(qtd + 1));
        });

        holder.btnDiminuir.setOnClickListener(v -> {
            int qtd = Integer.parseInt(holder.txtQuantidade.getText().toString());
            if (qtd > 1) {
                holder.txtQuantidade.setText(String.valueOf(qtd - 1));
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    private String formatPrice(double value) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return formatter.format(value);
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduto, btnAdicionarAoCarrinho;
        TextView txtNome, txtPreco, txtQuantidade, btnAumentar, btnDiminuir;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduto = itemView.findViewById(R.id.imgProduto);
            txtNome = itemView.findViewById(R.id.txtNome);
            txtPreco = itemView.findViewById(R.id.txtPreco);
            txtQuantidade = itemView.findViewById(R.id.txtQuantidade);
            btnAumentar = itemView.findViewById(R.id.btnAumentar);
            btnDiminuir = itemView.findViewById(R.id.btnDiminuir);
            btnAdicionarAoCarrinho = itemView.findViewById(R.id.btnAdicionarAoCarrinho);
        }
    }
}
