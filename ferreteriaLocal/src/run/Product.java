package run;

public class Product {
    private String name;
    private double price;
    private int stock;

    // 1. Constructor vacío
    public Product() {
        this.name = "Sin nombre";
        this.price = 0.0;
        this.stock = 0;
    }

    // 2. Constructor con name y price
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.stock = 0; // stock inicial en 0
    }

    // 3. Constructor con todos los atributos
    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getters y Setters con validación
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("❌ El nombre no puede estar vacío.");
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            throw new IllegalArgumentException("❌ El precio no puede ser negativo.");
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            throw new IllegalArgumentException("❌ El stock no puede ser negativo.");
        }
    }

    public String getInfo() {
        return "Producto: " + name + " | Precio: $" + price + " | Stock: " + stock;
    }
}
