package fatec.sp.gov.solarispower;

import java.io.Serializable;

public class Product implements Serializable {
    private String name;
    private String category;
    private double price;
    private int quantity;
    private String description;
    private int imageRes; // For drawable resource, or use Uri for actual images

    public Product(String name, String category, double price, int quantity, String description, int imageRes) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.description = description;
        this.imageRes = imageRes;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getImageRes() { return imageRes; }
    public void setImageRes(int imageRes) { this.imageRes = imageRes; }
}