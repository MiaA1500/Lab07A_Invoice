import java.util.ArrayList;
import java.util.Arrays;

public class Invoice {
    ArrayList<Item> items;

    public Invoice() {
        this.items = new ArrayList<Item>();
    }

    public void addItem(Item item){
        items.add(item);
    }

    public double calculateTotal(){
        double total = 0;
        for(Item item : items){
            total += item.calculateSubtotal();
        }
        return total;
    }
}
