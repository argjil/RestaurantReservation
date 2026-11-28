
package restaurant;

import java.io.Serializable;
import java.util.ArrayList;

public class Menu implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<MenuItem> items;

    public Menu() {
        items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void displayMenu() {
        System.out.println("\n--- RESTAURANT MENU ---");

        for (MenuItem item : items) {
            item.displayItem();
        }
    }

    public MenuItem findItem(int id) {
        for (MenuItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }

    public void removeItem(int id) {
        items.removeIf(item -> item.getId() == id);
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<MenuItem> items) {
        this.items = items;
    }

    public int getNextItemId() {
        int maxId = 0;

        for (MenuItem item : items) {
            maxId = Math.max(maxId, item.getId());
        }

        return maxId + 1;
    }
}
