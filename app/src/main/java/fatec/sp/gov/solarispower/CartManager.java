package fatec.sp.gov.solarispower;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static final String PREFS_NAME = "cart_prefs";
    private static final String CART_KEY = "cart_items";
    private SharedPreferences prefs;
    private Gson gson;

    public CartManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveCart(List<CartItem> items) {
        String json = gson.toJson(items);
        prefs.edit().putString(CART_KEY, json).apply();
    }

    public List<CartItem> loadCart() {
        String json = prefs.getString(CART_KEY, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<CartItem>>() {}.getType();
        List<CartItem> cart = gson.fromJson(json, type);
        return cart != null ? cart : new ArrayList<>();
    }

    public void addToCart(Product product) {
        List<CartItem> items = loadCart();
        for (CartItem item : items) {
            if (item.getProduct().getName().equals(product.getName()) &&
                    item.getProduct().getCategory().equals(product.getCategory())) {
                item.setQuantity(item.getQuantity() + 1);
                saveCart(items);
                return;
            }
        }
        items.add(new CartItem(product, 1));
        saveCart(items);
    }

    public void updateQuantity(Product product, int quantity) {
        List<CartItem> items = loadCart();
        List<CartItem> updated = new ArrayList<>();
        for (CartItem item : items) {
            if (item.getProduct().getName().equals(product.getName()) &&
                    item.getProduct().getCategory().equals(product.getCategory())) {
                if (quantity > 0) {
                    item.setQuantity(quantity);
                    updated.add(item);
                }
            } else {
                updated.add(item);
            }
        }
        saveCart(updated);
    }

    public void removeFromCart(Product product) {
        List<CartItem> items = loadCart();
        List<CartItem> updated = new ArrayList<>();
        for (CartItem item : items) {
            if (!(item.getProduct().getName().equals(product.getName()) &&
                    item.getProduct().getCategory().equals(product.getCategory()))) {
                updated.add(item);
            }
        }
        saveCart(updated);
    }

    public void clearCart() {
        prefs.edit().remove(CART_KEY).apply();
    }
}