
package restaurant;

import java.io.Serializable;
import java.util.ArrayList;

public class Order implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<MenuItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;

        for (MenuItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    public void displayOrder() {
        System.out.println("\n--- ORDER ---");

        for (MenuItem item : items) {
            item.displayItem();
        }

        System.out.println("Total: €" + calculateTotal());
    }
}
