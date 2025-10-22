public class Item {
    Product product;
    int quantity;

    public Item(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double calculateSubtotal(){
        return product.getPrice() * quantity;
    }

    public String toString(){
        return (product.getName() + "          "  + this.quantity + "          " + product.getPrice() + "          " + this.calculateSubtotal());
    }
}
