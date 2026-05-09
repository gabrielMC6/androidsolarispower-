package fatec.sp.gov.solarispower;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private static final String PREFS_NAME = "products_prefs";
    private static final String PRODUCTS_KEY = "products_list";
    private SharedPreferences prefs;
    private Gson gson;

    public ProductManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveProducts(List<Product> products) {
        String json = gson.toJson(products);
        prefs.edit().putString(PRODUCTS_KEY, json).apply();
    }

    public List<Product> loadProducts() {
        String json = prefs.getString(PRODUCTS_KEY, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<Product>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public void addProduct(Product product) {
        List<Product> products = loadProducts();
        products.add(product);
        saveProducts(products);
    }
}