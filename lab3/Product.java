import java.util.ArrayList;
import java.util.List;

public class Product {
    private String productName = "Unknown";
    private long price = 0;
    private boolean inStock = false;
    private List<String> tags = new ArrayList<>();

    public Product() {
        this.productName = "Unknown";
    }

    public Product(String name) {
        this.productName = name;
    }

    public Product(String name, int price) {
        this.productName = name;
        if (price > 0) {
            this.price = price;
        }
    }

    public Product(String name, int price, boolean stock) {
        this.productName= name;
        if (price > 0) {
            this.price = price;
        }
        this.inStock = stock;
    }

    public Product(String name, int price, boolean stock, List<String> tags) {
        if (name != null) {
            this.productName = name;
        }
        if (price > 0) {
            this.price = price;
        }
        this.inStock = stock;
        this.setTags(tags);
    }

    public Product(String name, int price, List<String> tags) {
        this.productName = name;
        this.price = price;
        this.setTags(tags);
    }

    public Product(Product product)
    {
        this.productName = product.productName;
        this.price = product.price;
        this.inStock = product.inStock;
        this.setTags(product.tags);
    }

    private void setTags(List<String> tags) {
        if (tags == null) {
            this.tags = new ArrayList<>();
        }
        else {
            this.tags = new ArrayList<>(tags);
        }
    }

    public void addTag(String tag) {
        this.tags.add(tag);
    }

    public List<String> getTags() {
        return tags;
    }
    
    public String toString() {
        return "Product{" +
                "productName='" + this.productName + '\'' +
                ", price=" + this.price +
                ", inStock=" + this.inStock +
                ", tags=" + this.tags +
                '}';
    }
}


